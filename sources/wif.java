// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wif implements rjf {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ wue c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ wif(Activity activity, String str, wue wueVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = wueVar;
        this.d = z;
        this.e = i;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        gjd gjdVar = (gjd) obj;
        jxb jxbVar = (jxb) obj2;
        if (gjdVar == null) {
            bjf.j(j41.Y(), jxbVar == null ? null : jxbVar.text);
            return;
        }
        Activity activity = this.a;
        String str = this.b;
        wue wueVar = this.c;
        jt4 b = ong.b(activity, str, gjdVar, wueVar);
        if (this.d) {
            bjf.g(activity, this.e, b, str, gjdVar, wueVar);
        }
    }
}
