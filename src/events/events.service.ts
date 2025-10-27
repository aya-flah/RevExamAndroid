import { Injectable } from '@nestjs/common';
import { InjectModel } from '@nestjs/mongoose';
import { Model } from 'mongoose';
import { Event } from './schemas/event.schema';

@Injectable()
export class EventsService {
  constructor(@InjectModel(Event.name) private eventModel: Model<Event>) {}

  async getAll(username: string): Promise<Event[]> {
    return this.eventModel.find({ username }).exec();
  }

  async create(event: Event): Promise<Event> {
    const newEvent = new this.eventModel(event);
    return newEvent.save();
  }

  // Seed static events (based on "Test Android" app with 6 static events)
  async seedStaticEvents(username: string) {
    const staticEvents = [
      { title: 'Disco Party Night', description: 'Lorem ipsum dolor sit amet...', username },
      { title: 'Deep Water', description: 'Lorem ipsum...', username },
      { title: 'Color Party', description: 'Lorem ipsum...', username },
      { title: 'Rock Party', description: 'Lorem ipsum...', username },
      { title: 'The Summer Party', description: 'Lorem ipsum...', username },
      { title: 'Another Party', description: 'Lorem ipsum...', username },
    ];
    return this.eventModel.insertMany(staticEvents);
  }
}