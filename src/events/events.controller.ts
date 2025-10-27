import { Controller, Get, Post, Body, UseGuards, Req } from '@nestjs/common';
import { EventsService } from './events.service';
import { Event } from './schemas/event.schema';
import { ApiTags, ApiBearerAuth } from '@nestjs/swagger';
import { AuthGuard } from '@nestjs/passport';

@ApiTags('events')
@Controller('events')
export class EventsController { 
  constructor(private eventsService: EventsService) {}

  @Get()
  @UseGuards(AuthGuard('jwt'))
  @ApiBearerAuth()
  async getAll(@Req() req) {
    return this.eventsService.getAll(req.user.email); // Use email as username identifier
  }

  @Post()
  @UseGuards(AuthGuard('jwt'))
  @ApiBearerAuth()
  async create(@Req() req, @Body() event: Event) {
    event.username = req.user.email; // Associate with logged-in user
    return this.eventsService.create(event);
  }
}