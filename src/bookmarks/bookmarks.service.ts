import { Injectable } from '@nestjs/common';
import { InjectModel } from '@nestjs/mongoose';
import { Model } from 'mongoose';
import { Bookmark } from './schemas/bookmark.schema';

@Injectable()
export class BookmarksService {
  constructor(@InjectModel(Bookmark.name) private bookmarkModel: Model<Bookmark>) {}

  async add(userId: string, matchId: string): Promise<Bookmark> {
    const bookmark = new this.bookmarkModel({ userId, matchId });
    return bookmark.save();
  }

  async getByUser(userId: string): Promise<Bookmark[]> {
    return this.bookmarkModel.find({ userId }).populate('matchId').exec();
  }

  async delete(id: string): Promise<any> {
    return this.bookmarkModel.deleteOne({ _id: id });
  }
}