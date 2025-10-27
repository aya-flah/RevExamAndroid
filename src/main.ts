import { NestFactory } from '@nestjs/core';
import { AppModule } from './app.module';
import { DocumentBuilder, SwaggerModule } from '@nestjs/swagger';

async function bootstrap() {
  const app = await NestFactory.create(AppModule);
  const config = new DocumentBuilder()
    .setTitle('NFL Backend API')
    .setDescription('API for NFL Android app with auth and data')
    .setVersion('1.0')
    .addBearerAuth() // For JWT auth in Swagger
    .build();
  const document = SwaggerModule.createDocument(app, config);
  SwaggerModule.setup('api', app, document); // Swagger at /api
  await app.listen(3000);
}
bootstrap();