// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zob b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ xob(zob zobVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = zobVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        zob zobVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    zobVar.l(cm3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                zobVar.g(cm3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
