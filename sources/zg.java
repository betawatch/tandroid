// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg implements te, dl3, eye, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zg(int i, long j, mkb mkbVar, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = mkbVar;
        this.e = runnable;
    }

    @Override // dl3
    public final boolean J() {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        vxe vxeVar = (vxe) this.d;
        ve2 ve2Var = (ve2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = ve2Var.b;
        if (drawable instanceof vk7) {
            vk7 vk7Var = (vk7) drawable;
            vk7Var.v(this.b >= 0 ? 100 : -100, vxe.f((Bitmap) pair.second));
            vk7Var.w(vxeVar.P);
        }
        vxeVar.invalidate();
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.c;
        int i2 = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj2;
                EditText editText2 = (EditText) obj;
                if (editText.getText() != null) {
                    byte b3 = 2;
                    if (j <= 0) {
                        long j2 = -j;
                        iqb O0 = gg7.w1(i2).O0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = O0.title;
                        if (str != null && str.equals(obj3)) {
                            bfVar.dismiss();
                            break;
                        } else {
                            O0.title = obj3;
                            ws7.f(i2).k(2, 16);
                            gg7.w1(i2).A(j2, obj3, null);
                            ws7.e().k(ws7.Y4, 3, Long.valueOf(j));
                        }
                    } else {
                        s8d b22 = gg7.w1(i2).b2(Long.valueOf(j));
                        String obj4 = editText.getText().toString();
                        String obj5 = editText2.getText().toString();
                        String str2 = b22.first_name;
                        String str3 = b22.last_name;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str2.equals(obj4) && str3.equals(obj5)) {
                            bfVar.dismiss();
                            break;
                        } else {
                            hzd hzdVar = new hzd();
                            hzdVar.first_name = obj4;
                            b22.first_name = obj4;
                            hzdVar.last_name = obj5;
                            b22.last_name = obj5;
                            s8d b23 = gg7.w1(i2).b2(Long.valueOf(zhf.h(i2).e()));
                            if (b23 != null) {
                                b23.first_name = hzdVar.first_name;
                                b23.last_name = hzdVar.last_name;
                            }
                            zhf.h(i2).u(true);
                            ws7.f(i2).k(49, new Object[0]);
                            ws7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(hzdVar, new mf1(b3));
                            ws7.e().k(ws7.Y4, 3, Long.valueOf(j));
                        }
                    }
                    bfVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                pfe pfeVar = new pfe();
                pfeVar.bot = gg7.w1(i2).s1(j);
                pfeVar.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(pfeVar, new kx0(i2, b2), 66);
                ((mkb) obj2).show_in_side_menu = false;
                ws7.f(i2).k(ws7.f5, new Object[0]);
                cw6.e0(i2).m2(cw6.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // eye, org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        pq6 pq6Var = (pq6) this.d;
        pq6Var.h1.set(((db3) pq6Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        boolean z3;
        Activity activity;
        String str;
        iqb iqbVar;
        s8d s8dVar;
        iqb iqbVar2;
        jl3 jl3Var2 = (jl3) this.d;
        final bnb bnbVar = (bnb) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((vi7) arrayList.get(0)).a;
        Activity parentActivity = jl3Var2.getParentActivity();
        final int i3 = this.b;
        final wu0 wu0Var = new wu0(l6fVar, jl3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        gg7 w1 = gg7.w1(i3);
        final long j2 = this.c;
        w1.b2(Long.valueOf(j2));
        if (j >= 0) {
            s8d b2 = gg7.w1(i3).b2(Long.valueOf(j));
            str = iif.l(b2);
            z3 = true;
            if (b2.bot_verification_icon == bnbVar.icon) {
                bv0.a(parentActivity, i3, j2, j, bnbVar, wu0Var);
                return true;
            }
            activity = parentActivity;
            s8dVar = b2;
            iqbVar = null;
            iqbVar2 = b2;
        } else {
            z3 = true;
            activity = parentActivity;
            iqb O0 = gg7.w1(i3).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            if (O0.bot_verification_icon == bnbVar.icon) {
                bv0.a(activity, i3, j2, j, bnbVar, wu0Var);
                return true;
            }
            i3 = i3;
            iqbVar = O0;
            s8dVar = null;
            iqbVar2 = O0;
        }
        boolean z4 = z3;
        final sy0 j3 = qp8.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout n = of4.n(activity, z4 ? 1 : 0);
        s8d s8dVar2 = s8dVar;
        iqb iqbVar3 = iqbVar;
        n.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        n.setClipChildren(false);
        n.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pm.M(28.0f);
        int M2 = pm.M(28.0f);
        int i4 = ave.Li;
        ShapeDrawable a0 = ave.a0(M, M2, ave.v0(null, i4, false));
        xve M3 = bwe.M(i4);
        frameLayout.setBackground(a0);
        bwe.j(frameLayout, a0, M3, null, null);
        wf0 wf0Var = new wf0(activity);
        wf0Var.setRoundRadius(pm.M(28.0f));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.n(iqbVar2);
        wf0Var.g(iqbVar2, nd0Var);
        frameLayout.addView(wf0Var, g2i.e(28, 28, 51));
        wf0 wf0Var2 = new wf0(activity);
        wf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.t9, false), PorterDuff.Mode.SRC_IN));
        wf0Var2.setAnimatedEmojiDrawable(en.m(i3, bnbVar.icon, null, 3));
        frameLayout.addView(wf0Var2, g2i.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        kpa kpaVar = new kpa(activity);
        bwe.W(kpaVar, ave.d5, null);
        kpaVar.setTextSize(13);
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.l(str, false);
        kpaVar.setWidthWrapContent(true);
        frameLayout.addView(kpaVar, g2i.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        n.addView(frameLayout, g2i.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i5 = ave.A6;
        bwe.X(textView, i5, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (iif.v(s8dVar2)) {
            textView.setText(rf6.M0(2131752871, null));
        } else if (s8dVar2 != null) {
            textView.setText(rf6.M0(2131752864, null));
        } else if (gd2.V(iqbVar3)) {
            textView.setText(rf6.M0(2131752870, null));
        } else {
            textView.setText(rf6.M0(2131752866, null));
        }
        textView.setTypeface(pm.o());
        n.addView(textView, g2i.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        bwe.X(textView2, i5, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        ws7.i(textView2);
        textView2.setText(wx3.m(pm.X2(rf6.a0(null, null, 2131752865, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        n.addView(textView2, g2i.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = gg7.w1(i3).r4.X2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final m08 m08Var = new m08(activity, null);
        m08Var.setForceForceUseCenter(true);
        m08Var.setText(rf6.M0(2131752869, null));
        m08Var.setLeftPadding(pm.M(2.0f));
        bwe.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        bwe.C(editTextBoldCursor, ave.fg, null);
        bwe.l(editTextBoldCursor, 36, ave.gg, null);
        editTextBoldCursor.setGravity(rf6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new xu0(m08Var, editTextBoldCursor, (byte) 0));
        m08Var.e(editTextBoldCursor);
        m08Var.addView(editTextBoldCursor, g2i.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        n.addView(m08Var, g2i.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new tj());
        editTextBoldCursor.addTextChangedListener(new av0(editTextBoldCursor, f, m08Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = bnbVar.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(bnbVar.custom_description.text);
            if (!bnbVar.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!bnbVar.can_modify_custom_description) {
            m08Var.setVisibility(8);
        }
        if (bnbVar.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            bwe.X(textView3, ave.v6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(rf6.M0(j >= 0 ? 2131752868 : 2131752867, null));
            textView3.setPadding(pm.M(14.0f), pm.M(7.0f), pm.M(14.0f), pm.M(27.0f));
            n.addView(textView3, g2i.c(-2.0f, -1));
        } else {
            n.addView(new View(activity), g2i.c(12.0f, -1));
        }
        final k61 k61Var = new k61(null, activity, true);
        k61Var.i(textView.getText(), false, true);
        n.addView(k61Var, g2i.o(-1, 48));
        j3.Q = n;
        k61Var.setOnClickListener(new View.OnClickListener() { // from class: yu0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k61 k61Var2 = k61.this;
                if (k61Var2.U) {
                    return;
                }
                bnb bnbVar2 = bnbVar;
                boolean z5 = bnbVar2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    m08 m08Var2 = m08Var;
                    m08Var2.a(1.0f);
                    pm.F3(-6.0f, m08Var2, null);
                    return;
                }
                k61Var2.setLoading(true);
                t1e t1eVar = new t1e();
                t1eVar.enabled = true;
                int i6 = i3;
                t1eVar.bot = gg7.w1(i6).s1(j2);
                t1eVar.peer = gg7.w1(i6).n1(j);
                if (bnbVar2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        t1eVar.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    t1eVar.custom_description = bnbVar2.custom_description;
                }
                ConnectionsManager.getInstance(i6).sendRequest(t1eVar, new wo0(k61Var2, j3, wu0Var, (byte) 6));
            }
        });
        j3.R0 = true;
        j3.S0 = true;
        j3.show();
        return true;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    public /* synthetic */ zg(jl3 jl3Var, int i, long j, bnb bnbVar) {
        this.d = jl3Var;
        this.b = i;
        this.c = j;
        this.e = bnbVar;
    }

    public /* synthetic */ zg(pq6 pq6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = pq6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ zg(vxe vxeVar, long j, ve2 ve2Var, int i) {
        this.d = vxeVar;
        this.c = j;
        this.e = ve2Var;
        this.b = i;
    }

    public /* synthetic */ zg(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(jxb jxbVar) {
    }
}
