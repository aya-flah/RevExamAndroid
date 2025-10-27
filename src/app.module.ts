import { Module } from '@nestjs/common';
import { MongooseModule } from '@nestjs/mongoose';
import { AuthModule } from './auth/auth.module';
import { MatchesModule } from './matches/matches.module';
import { BookmarksModule } from './bookmarks/bookmarks.module';
import { EventsModule } from './events/events.module';

@Module({
  imports: [
    MongooseModule.forRoot('mongodb://localhost:27017/nfl-db'), // Replace with your MongoDB URI
    AuthModule,
    MatchesModule,
    BookmarksModule,
    EventsModule,
  ],
})
export class AppModule {}