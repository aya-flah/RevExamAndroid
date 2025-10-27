import { Injectable } from '@nestjs/common';
import { InjectModel } from '@nestjs/mongoose';
import { Model } from 'mongoose';
import { Match } from './schemas/match.schema';

@Injectable()
export class MatchesService {
  constructor(@InjectModel(Match.name) private matchModel: Model<Match>) {}

  async getAll(): Promise<Match[]> {
    return this.matchModel.find().exec();
  }

  async create(match: Match): Promise<Match> {
    const newMatch = new this.matchModel(match);
    return newMatch.save();
  }

  // Seed static matches if needed
  async seedStaticMatches() {
    const staticMatches = [
      { team1: 'Buffalo Bills', team2: 'Atlanta Falcons', date: '03/11/2024' },
      // Add more from exam
    ];
    return this.matchModel.insertMany(staticMatches);
  }
}