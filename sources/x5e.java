// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x5e implements xb6, wb6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ xfe c;

    public /* synthetic */ x5e(xfe xfeVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = xfeVar;
    }

    @Override // xb6
    public final void a(String str) {
        o6e.z0(this.a, str, this.b, this.c);
    }

    @Override // wb6
    public final void n(Exception exc) {
        o6e.z0(this.a, "en", this.b, this.c);
    }
}
