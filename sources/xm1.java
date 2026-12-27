// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xm1 extends en1 {
    public final en1 a;
    public final en1 b;

    public xm1(en1 en1Var, en1 en1Var2) {
        this.a = en1Var;
        en1Var2.getClass();
        this.b = en1Var2;
    }

    @Override // en1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
