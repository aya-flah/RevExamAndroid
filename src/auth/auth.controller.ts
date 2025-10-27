import { Controller, Post, Body, UseGuards } from '@nestjs/common';
import { AuthService } from './auth.service';
import { ApiTags, ApiBearerAuth, ApiBody } from '@nestjs/swagger';
import { AuthGuard } from '@nestjs/passport';

@ApiTags('auth')
@Controller('auth')
export class AuthController {
  constructor(private authService: AuthService) {}

  @Post('register')
  @ApiBody({ description: 'Register user', type: Object }) // For Swagger
  async register(@Body() body: { email: string; password: string }) {
    return this.authService.register(body.email, body.password);
  }

  @Post('login')
  @ApiBody({ description: 'Login user', type: Object })
  async login(@Body() body: { email: string; password: string }) {
    return this.authService.login(body.email, body.password);
  }

  @Post('protected')
  @UseGuards(AuthGuard('jwt'))
  @ApiBearerAuth() // Requires JWT in Swagger
  protectedRoute() {
    return { message: 'Protected route accessed' };
  }
}