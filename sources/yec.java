// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class yec implements u56, t56 {
    public final /* synthetic */ lfc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ jfc c;

    public /* synthetic */ yec(lfc lfcVar, TL_stories.StoryItem storyItem, jfc jfcVar) {
        this.a = lfcVar;
        this.b = storyItem;
        this.c = jfcVar;
    }

    @Override // u56
    public final void a(String str) {
        bm.f3(new d2b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // t56
    public final void k(Exception exc) {
        bm.f3(new jub(this.a, this.b, this.c, (byte) 10));
    }
}
