// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wec implements s56, r56 {
    public final /* synthetic */ jfc a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ hfc c;

    public /* synthetic */ wec(jfc jfcVar, TL_stories.StoryItem storyItem, hfc hfcVar) {
        this.a = jfcVar;
        this.b = storyItem;
        this.c = hfcVar;
    }

    @Override // s56
    public final void a(String str) {
        bm.f3(new b2b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 18));
    }

    @Override // r56
    public final void k(Exception exc) {
        bm.f3(new hub(this.a, this.b, this.c, (byte) 10));
    }
}
