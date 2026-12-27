// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yc extends LinearLayout implements m28 {
    public static final /* synthetic */ int h = 0;
    public final int a;
    public final e b;
    public final bqd c;
    public final xc d;
    public int e;
    public boolean f;

    public yc(Context context, int i, e eVar, bqd bqdVar) {
        super(context);
        this.e = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.a = i;
        this.b = eVar;
        this.c = bqdVar;
        setOrientation(0);
        setGravity(16);
        xc xcVar = new xc(this, context);
        this.d = xcVar;
        xcVar.setOnClickListener(new j1(this, (byte) 7));
        y4h.b(xcVar, 0.05f, 1.2f);
        addView(xcVar, hyg.r(-2, 26, 16));
        a();
    }

    public final void a() {
        String M0;
        qc c = qc.c(this.a);
        TL_agent.settings settingsVar = c.d;
        int i = fqd.Fe;
        bqd bqdVar = this.c;
        int u0 = fqd.u0(i, bqdVar);
        String str = settingsVar == null ? null : !TextUtils.isEmpty(settingsVar.model_name) ? settingsVar.model_name : settingsVar.model;
        xc xcVar = this.d;
        TextView textView = xcVar.a;
        TextView textView2 = xcVar.b;
        if (TextUtils.isEmpty(str)) {
            str = oo6.M0(2131754273, null);
        }
        textView.setText(str);
        xcVar.a.setTextColor(u0);
        String b = c.b();
        b.getClass();
        switch (b) {
            case "expert":
                M0 = oo6.M0(2131754279, null);
                break;
            case "fast":
                M0 = oo6.M0(2131754278, null);
                break;
            case "ultra":
                M0 = oo6.M0(2131754275, null);
                break;
            default:
                M0 = oo6.M0(2131754277, null);
                break;
        }
        textView2.setText(M0);
        textView2.setTextColor(fqd.q1(0.5f, u0));
        textView2.setVisibility((settingsVar == null || !settingsVar.effort_supported) ? 8 : 0);
        if (!this.f || xcVar.getBackground() != null) {
            this.f = true;
            int M = an.M(13.0f);
            int q1 = fqd.q1(0.06f, fqd.u0(i, bqdVar));
            int q12 = fqd.q1(0.12f, u0);
            xcVar.setBackground(fqd.h0(M, M, M, M, q1, q12, q12));
        }
        xcVar.requestLayout();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fd fdVar;
        if (i == q28.g4) {
            a();
            e eVar = this.b;
            if (!(eVar instanceof qx1) || (fdVar = ((qx1) eVar).xc) == null) {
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
        q28.f(this.a).a(this, q28.g4);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.a).n(this, q28.g4);
    }

    public void setChipMaxWidth(int i) {
        if (this.e != i) {
            this.e = i;
            this.d.requestLayout();
        }
    }
}
