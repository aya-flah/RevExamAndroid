import { Prop, Schema, SchemaFactory } from '@nestjs/mongoose';
import { Document } from 'mongoose';
import * as mongoose from 'mongoose';
import { ApiProperty } from '@nestjs/swagger';

@Schema()
export class Bookmark extends Document {
  @ApiProperty({ description: 'User ID' })
  @Prop({ type: mongoose.Schema.Types.ObjectId, ref: 'User' })
  userId: string;

  @ApiProperty({ description: 'Match ID' })
  @Prop({ type: mongoose.Schema.Types.ObjectId, ref: 'Match' })
  matchId: string;
}

export const BookmarkSchema = SchemaFactory.createForClass(Bookmark);