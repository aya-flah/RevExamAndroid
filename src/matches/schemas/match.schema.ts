import { Prop, Schema, SchemaFactory } from '@nestjs/mongoose';
import { Document } from 'mongoose';
import { ApiProperty } from '@nestjs/swagger';

@Schema()
export class Match extends Document {
  @ApiProperty({ description: 'Team 1 name' })
  @Prop({ required: true })
  team1: string;

  @ApiProperty({ description: 'Team 2 name' })
  @Prop({ required: true })
  team2: string;

  @ApiProperty({ description: 'Match date' })
  @Prop({ required: true })
  date: string;

  @ApiProperty({ description: 'Match time' })
  @Prop({ required: true })
  time: string;

  @ApiProperty({ description: 'Team 1 image URL or resource ID' })
  @Prop({ required: true })
  imageteam1: string;

  @ApiProperty({ description: 'Team 2 image URL or resource ID' })
  @Prop({ required: true })
  imageteam2: string;
}

export const MatchSchema = SchemaFactory.createForClass(Match);