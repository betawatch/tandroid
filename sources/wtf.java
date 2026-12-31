// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wtf extends qz5 {
    public final /* synthetic */ s8d l1;
    public final /* synthetic */ iqb m1;
    public final /* synthetic */ String n1;
    public final /* synthetic */ h4c o1;
    public final /* synthetic */ boolean p1;
    public final /* synthetic */ boolean q1;
    public final /* synthetic */ Activity r1;
    public final /* synthetic */ e s1;
    public final /* synthetic */ l5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wtf(Context context, iqb iqbVar, s8d s8dVar, iqb iqbVar2, String str, h4c h4cVar, boolean z, boolean z2, Activity activity, e eVar, l5 l5Var) {
        super(context, iqbVar);
        this.l1 = s8dVar;
        this.m1 = iqbVar2;
        this.n1 = str;
        this.o1 = h4cVar;
        this.p1 = z;
        this.q1 = z2;
        this.r1 = activity;
        this.s1 = eVar;
        this.t1 = l5Var;
    }

    @Override // qz5
    public final void y0() {
        pei.b(this.l1, this.m1, this.n1, this.o1, true, this.p1, this.q1, false, this.r1, this.s1, this.t1, false, false, false);
    }
}
