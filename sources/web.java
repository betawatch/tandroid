// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class web implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xeb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ web(xeb xebVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = xebVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        xeb xebVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    xebVar.l(fi3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                xebVar.g(fi3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
