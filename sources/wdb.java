// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class wdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ydb b;
    public final /* synthetic */ TL_stories.PeerStories c;

    public /* synthetic */ wdb(ydb ydbVar, TL_stories.PeerStories peerStories, byte b) {
        this.a = b;
        this.b = ydbVar;
        this.c = peerStories;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stories.PeerStories peerStories = this.c;
        ydb ydbVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < peerStories.stories.size(); i++) {
                    ydbVar.l(uh3.n(peerStories.peer), peerStories.stories.get(i));
                }
                break;
            default:
                ydbVar.g(uh3.n(peerStories.peer), peerStories);
                break;
        }
    }
}
