// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vif implements qjf {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ave c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ vif(Activity activity, String str, ave aveVar, boolean z, int i) {
        this.a = activity;
        this.b = str;
        this.c = aveVar;
        this.d = z;
        this.e = i;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        kjd kjdVar = (kjd) obj;
        bvb bvbVar = (bvb) obj2;
        if (kjdVar == null) {
            ajf.j(d41.Y(), bvbVar == null ? null : bvbVar.text);
            return;
        }
        Activity activity = this.a;
        String str = this.b;
        ave aveVar = this.c;
        pr4 b = eng.b(activity, str, kjdVar, aveVar);
        if (this.d) {
            ajf.g(activity, this.e, b, str, kjdVar, aveVar);
        }
    }
}
