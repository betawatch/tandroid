// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ypb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ xpb(ypb ypbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = ypbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        ypb ypbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    ypbVar.l(dm3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                ypbVar.g(dm3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
