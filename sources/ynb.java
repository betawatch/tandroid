// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ynb extends TL_stories.StoryItem {
    public final aob a;

    public ynb(aob aobVar, long j, j0c j0cVar) {
        this.a = aobVar;
        this.dialogId = j;
        TLRPC.MessageMedia messageMedia = j0cVar.media;
        this.media = messageMedia;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            document.date = j0cVar.date;
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo != null) {
            photo.date = j0cVar.date;
        }
    }
}
