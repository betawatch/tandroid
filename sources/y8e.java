// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class y8e implements zb6, yb6 {
    public final /* synthetic */ l9e a;
    public final /* synthetic */ TL_stories.StoryItem b;
    public final /* synthetic */ j9e c;

    public /* synthetic */ y8e(l9e l9eVar, TL_stories.StoryItem storyItem, j9e j9eVar) {
        this.a = l9eVar;
        this.b = storyItem;
        this.c = j9eVar;
    }

    @Override // zb6
    public final void a(String str) {
        an.h3(new nbb((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (byte) 19));
    }

    @Override // yb6
    public final void n(Exception exc) {
        an.h3(new yob((Object) this.a, (Object) this.b, (Object) this.c, (byte) 21));
    }
}
