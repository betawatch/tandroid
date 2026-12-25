// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yc extends LinearLayout implements r28 {
    public static final /* synthetic */ int h = 0;
    public final int a;
    public final e b;
    public final z6c c;
    public final xc d;
    public int e;
    public boolean f;

    public yc(Context context, int i, e eVar, z6c z6cVar) {
        super(context);
        this.e = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.a = i;
        this.b = eVar;
        this.c = z6cVar;
        setOrientation(0);
        setGravity(16);
        xc xcVar = new xc(this, context);
        this.d = xcVar;
        xcVar.setOnClickListener(new j1(this, (byte) 7));
        slf.b(xcVar, 0.05f, 1.2f);
        addView(xcVar, eff.r(-2, 26, 16));
        a();
    }

    public final void a() {
        String M0;
        qc c = qc.c(this.a);
        TL_agent.settings settingsVar = c.d;
        int i = d7c.Fe;
        z6c z6cVar = this.c;
        int u0 = d7c.u0(i, z6cVar);
        String str = settingsVar == null ? null : !TextUtils.isEmpty(settingsVar.model_name) ? settingsVar.model_name : settingsVar.model;
        xc xcVar = this.d;
        TextView textView = xcVar.a;
        TextView textView2 = xcVar.b;
        if (TextUtils.isEmpty(str)) {
            str = uo6.M0(2131754273, null);
        }
        textView.setText(str);
        xcVar.a.setTextColor(u0);
        String b = c.b();
        b.getClass();
        switch (b) {
            case "expert":
                M0 = uo6.M0(2131754279, null);
                break;
            case "fast":
                M0 = uo6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = uo6.M0(2131754275, null);
                break;
            default:
                M0 = uo6.M0(2131754277, null);
                break;
        }
        textView2.setText(M0);
        textView2.setTextColor(d7c.q1(0.5f, u0));
        textView2.setVisibility((settingsVar == null || !settingsVar.effort_supported) ? 8 : 0);
        if (!this.f || xcVar.getBackground() != null) {
            this.f = true;
            int M = cn.M(13.0f);
            int q1 = d7c.q1(0.06f, d7c.u0(i, z6cVar));
            int q12 = d7c.q1(0.12f, u0);
            xcVar.setBackground(d7c.h0(M, M, M, M, q1, q12, q12));
        }
        xcVar.requestLayout();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fd fdVar;
        if (i == v28.g4) {
            a();
            e eVar = this.b;
            if (!(eVar instanceof wx1) || (fdVar = ((wx1) eVar).wc) == null) {
                return;
            }
            bd bdVar = fdVar.H;
            if (fdVar.c.g(fdVar)) {
                bdVar.c();
                bdVar.d(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.a).a(this, v28.g4);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.a).n(this, v28.g4);
    }

    public void setChipMaxWidth(int i) {
        if (this.e != i) {
            this.e = i;
            this.d.requestLayout();
        }
    }
}
