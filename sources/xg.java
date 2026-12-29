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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements re, um3, ipe, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xg(int i, long j, wrb wrbVar, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = wrbVar;
        this.e = runnable;
    }

    @Override // um3
    public final boolean K() {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        zoe zoeVar = (zoe) this.d;
        hg2 hg2Var = (hg2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = hg2Var.b;
        if (drawable instanceof bp7) {
            bp7 bp7Var = (bp7) drawable;
            bp7Var.v(this.b >= 0 ? 100 : -100, zoe.f((Bitmap) pair.second));
            bp7Var.w(zoeVar.P);
        }
        zoeVar.invalidate();
    }

    @Override // ipe
    public final void run() {
        mu6 mu6Var = (mu6) this.d;
        mu6Var.h1.set(((sc3) mu6Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        boolean z3;
        Activity activity;
        String str;
        bxb bxbVar;
        k2d k2dVar;
        bxb bxbVar2;
        an3 an3Var2 = (an3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((bn7) arrayList.get(0)).a;
        Activity parentActivity = an3Var2.getParentActivity();
        final int i3 = this.b;
        final hv0 hv0Var = new hv0(xxeVar, an3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        mk7 w1 = mk7.w1(i3);
        final long j2 = this.c;
        w1.b2(Long.valueOf(j2));
        if (j >= 0) {
            k2d b2 = mk7.w1(i3).b2(Long.valueOf(j));
            str = faf.l(b2);
            z3 = true;
            if (b2.bot_verification_icon == botVerifierSettings.icon) {
                mv0.a(parentActivity, i3, j2, j, botVerifierSettings, hv0Var);
                return true;
            }
            activity = parentActivity;
            k2dVar = b2;
            bxbVar = null;
            bxbVar2 = b2;
        } else {
            z3 = true;
            activity = parentActivity;
            bxb O0 = mk7.w1(i3).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            if (O0.bot_verification_icon == botVerifierSettings.icon) {
                mv0.a(activity, i3, j2, j, botVerifierSettings, hv0Var);
                return true;
            }
            i3 = i3;
            bxbVar = O0;
            k2dVar = null;
            bxbVar2 = O0;
        }
        boolean z4 = z3;
        final dz0 j3 = nu8.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = sh4.m(activity, z4 ? 1 : 0);
        k2d k2dVar2 = k2dVar;
        bxb bxbVar3 = bxbVar;
        m.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = nm.M(28.0f);
        int M2 = nm.M(28.0f);
        int i4 = yle.Li;
        ShapeDrawable a0 = yle.a0(M, M2, yle.v0(null, i4, false));
        wme M3 = ane.M(i4);
        frameLayout.setBackground(a0);
        ane.j(frameLayout, a0, M3, null, null);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.n(bxbVar2);
        cg0Var.g(bxbVar2, sd0Var);
        frameLayout.addView(cg0Var, euh.e(28, 28, 51));
        cg0 cg0Var2 = new cg0(activity);
        cg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.t9, false), PorterDuff.Mode.SRC_IN));
        cg0Var2.setAnimatedEmojiDrawable(cn.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(cg0Var2, euh.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        bwa bwaVar = new bwa(activity);
        ane.W(bwaVar, yle.d5, null);
        bwaVar.setTextSize(13);
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.l(str, false);
        bwaVar.setWidthWrapContent(true);
        frameLayout.addView(bwaVar, euh.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, euh.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i5 = yle.A6;
        ane.X(textView, i5, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (faf.v(k2dVar2)) {
            textView.setText(fj6.M0(2131752871, null));
        } else if (k2dVar2 != null) {
            textView.setText(fj6.M0(2131752864, null));
        } else if (qe2.V(bxbVar3)) {
            textView.setText(fj6.M0(2131752870, null));
        } else {
            textView.setText(fj6.M0(2131752866, null));
        }
        textView.setTypeface(nm.o());
        m.addView(textView, euh.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        ane.X(textView2, i5, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        ex7.i(textView2);
        textView2.setText(oz3.m(nm.X2(fj6.a0(null, null, 2131752865, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, euh.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = mk7.w1(i3).r4.X2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final w48 w48Var = new w48(activity, null);
        w48Var.setForceForceUseCenter(true);
        w48Var.setText(fj6.M0(2131752869, null));
        w48Var.setLeftPadding(nm.M(2.0f));
        ane.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        ane.C(editTextBoldCursor, yle.fg, null);
        ane.l(editTextBoldCursor, 36, yle.gg, null);
        editTextBoldCursor.setGravity(fj6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new iv0(w48Var, editTextBoldCursor, (byte) 0));
        w48Var.e(editTextBoldCursor);
        w48Var.addView(editTextBoldCursor, euh.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(w48Var, euh.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new rj());
        editTextBoldCursor.addTextChangedListener(new lv0(editTextBoldCursor, f, w48Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            w48Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            ane.X(textView3, yle.v6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(fj6.M0(j >= 0 ? 2131752868 : 2131752867, null));
            textView3.setPadding(nm.M(14.0f), nm.M(7.0f), nm.M(14.0f), nm.M(27.0f));
            m.addView(textView3, euh.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), euh.c(12.0f, -1));
        }
        final w61 w61Var = new w61(null, activity, true);
        w61Var.i(textView.getText(), false, true);
        m.addView(w61Var, euh.o(-1, 48));
        j3.Q = m;
        w61Var.setOnClickListener(new View.OnClickListener() { // from class: jv0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w61 w61Var2 = w61.this;
                if (w61Var2.U) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    w48 w48Var2 = w48Var;
                    w48Var2.a(1.0f);
                    nm.F3(-6.0f, w48Var2, null);
                    return;
                }
                w61Var2.setLoading(true);
                rsd rsdVar = new rsd();
                rsdVar.enabled = true;
                int i6 = i3;
                rsdVar.bot = mk7.w1(i6).s1(j2);
                rsdVar.peer = mk7.w1(i6).n1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        rsdVar.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    rsdVar.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i6).sendRequest(rsdVar, new dp0(w61Var2, j3, hv0Var, (byte) 6));
            }
        });
        j3.R0 = true;
        j3.S0 = true;
        j3.show();
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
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
                        bxb O0 = mk7.w1(i2).O0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = O0.title;
                        if (str != null && str.equals(obj3)) {
                            zeVar.dismiss();
                            break;
                        } else {
                            O0.title = obj3;
                            ex7.f(i2).k(2, 16);
                            mk7.w1(i2).A(j2, obj3, null);
                            ex7.e().k(ex7.Y4, 3, Long.valueOf(j));
                        }
                    } else {
                        k2d b22 = mk7.w1(i2).b2(Long.valueOf(j));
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
                            zeVar.dismiss();
                            break;
                        } else {
                            fqd fqdVar = new fqd();
                            fqdVar.first_name = obj4;
                            b22.first_name = obj4;
                            fqdVar.last_name = obj5;
                            b22.last_name = obj5;
                            k2d b23 = mk7.w1(i2).b2(Long.valueOf(t9f.h(i2).e()));
                            if (b23 != null) {
                                b23.first_name = fqdVar.first_name;
                                b23.last_name = fqdVar.last_name;
                            }
                            t9f.h(i2).u(true);
                            ex7.f(i2).k(49, new Object[0]);
                            ex7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(fqdVar, new bg1(b3));
                            ex7.e().k(ex7.Y4, 3, Long.valueOf(j));
                        }
                    }
                    zeVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                o6e o6eVar = new o6e();
                o6eVar.bot = mk7.w1(i2).s1(j);
                o6eVar.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(o6eVar, new vx0(i2, b2), 66);
                ((wrb) obj2).show_in_side_menu = false;
                ex7.f(i2).k(ex7.f5, new Object[0]);
                zz6.e0(i2).m2(zz6.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ xg(an3 an3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = an3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ xg(mu6 mu6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = mu6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ xg(zoe zoeVar, long j, hg2 hg2Var, int i) {
        this.d = zoeVar;
        this.c = j;
        this.e = hg2Var;
        this.b = i;
    }

    public /* synthetic */ xg(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
