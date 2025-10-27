import { Prop, Schema, SchemaFactory } from '@nestjs/mongoose';
import { Document } from 'mongoose';
import { ApiProperty } from '@nestjs/swagger';

@Schema()
export class Event extends Document {
  @ApiProperty({ description: 'Event title' })
  @Prop({ required: true })
  title: string;

  @ApiProperty({ description: 'Event description' })
  @Prop({ required: true })
  description: string;

  @ApiProperty({ description: 'Associated user username' })
  @Prop({ required: true })
  username: string;
}

export const EventSchema = SchemaFactory.createForClass(Event);