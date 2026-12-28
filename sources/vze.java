// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vze implements b66, a66 {
    public final /* synthetic */ i0f a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ g0f c;

    public /* synthetic */ vze(i0f i0fVar, TL_stories.StoryItem storyItem, g0f g0fVar) {
        this.a = i0fVar;
        this.b = storyItem;
        this.c = g0fVar;
    }

    @Override // b66
    public final void a(String str) {
        nm.h3(new k0b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 19));
    }

    @Override // a66
    public final void o(Exception exc) {
        nm.h3(new pdb(this.a, this.b, this.c, (byte) 20));
    }
}
