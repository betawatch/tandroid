// default package

import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zr4 extends as4 {
    public final /* synthetic */ Iterable[] a;

    public zr4(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        yr4 yr4Var = new yr4(this, this.a.length);
        s16 s16Var = new s16();
        s16Var.b = r16.e;
        s16Var.c = yr4Var;
        return s16Var;
    }
}
