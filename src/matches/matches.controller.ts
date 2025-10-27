import { Controller, Get, Post, Body, UseGuards } from '@nestjs/common';
import { MatchesService } from './matches.service';
import { Match } from './schemas/match.schema';
import { ApiTags, ApiBearerAuth } from '@nestjs/swagger';
import { AuthGuard } from '@nestjs/passport';

@ApiTags('matches')
@Controller('matches')
export class MatchesController {
  constructor(private matchesService: MatchesService) {}

  @Get()
  @UseGuards(AuthGuard('jwt'))
  @ApiBearerAuth()
  async getAll() {
    return this.matchesService.getAll();
  }

  @Post()
  @UseGuards(AuthGuard('jwt'))
  @ApiBearerAuth()
  async create(@Body() match: Match) {
    return this.matchesService.create(match);
  }
}