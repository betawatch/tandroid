// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yd2 {
    public final td2 a;
    public qd0 b;
    public ysb c;
    public int d;
    public Drawable e;

    public yd2(td2 td2Var) {
        this.a = td2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        td2 td2Var = this.a;
        boolean J4 = td2Var.S5.J4();
        ca7 ca7Var = td2Var.S5;
        if (ca7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = ca7Var.P3() ? jwb.O4 : jwb.P4;
            if (this.e == null) {
                this.e = td2Var.getContext().getResources().getDrawable(td2Var.S5.J4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int w0 = jwb.w0(td2Var.S5.P3() ? jwb.Mb : jwb.ud, td2Var.fc);
            if (this.d != w0) {
                Drawable drawable3 = this.e;
                this.d = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (ca7Var.P3()) {
            drawable = jwb.O4;
            if (td2Var.S5.J4()) {
                td2Var.B2();
                drawable2 = td2Var.d2("drawableMsgOutCallVideo");
            } else {
                drawable2 = td2Var.d2(td2Var.B2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = td2Var.S5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? jwb.P4 : jwb.Q4;
            drawable2 = td2Var.B2() ? jwb.H4[J4 ? 1 : 0] : jwb.G4[J4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (td2Var.S5.P3()) {
            jwb.O2.setColor(jwb.w0(jwb.Wc, td2Var.fc));
            jwb.S2.setColor(jwb.w0(td2Var.B2() ? jwb.ec : jwb.jc, td2Var.fc));
        } else {
            jwb.O2.setColor(jwb.w0(jwb.Vc, td2Var.fc));
            jwb.S2.setColor(jwb.w0(td2Var.B2() ? jwb.fe : jwb.ee, td2Var.fc));
        }
        td2Var.V9 = true;
        int M = td2Var.S5.P3() ? am.M(16.0f) + (td2Var.f7 - td2Var.d7) : td2Var.d3() ? am.M(74.0f) : am.M(25.0f);
        td2Var.U3 = M;
        if (jh6.a0) {
            M = gp9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (td2Var.n2 != null) {
            canvas.save();
            canvas.translate(i, am.M(12.0f) + td2Var.jb);
            td2Var.n2.draw(canvas);
            canvas.restore();
        }
        if (td2Var.g3 != null) {
            canvas.save();
            canvas.translate(am.M(jh6.a0 ? -19.0f : 19.0f) + i, am.M(37.0f) + td2Var.jb);
            td2Var.g3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(am.M(6.0f) + am.M(jh6.a0 ? -19.0f : 19.0f) + i + td2Var.h3, am.M(36.0f) + td2Var.jb);
            this.b.g(canvas);
            canvas.translate(this.b.A + am.M(5.0f), am.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, jwb.S2.getColor(), canvas);
            canvas.restore();
        }
        rg0.s((i + ((!jh6.a0 || (staticLayout = td2Var.g3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - am.M(1.0f), am.M(37.0f) + td2Var.jb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = td2Var.I2[0];
        if (drawable6 != null && td2Var.K2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = td2Var.F;
        boolean z2 = td2Var.E;
        if (z) {
            if (z2) {
                td2Var.V3 = am.M(18.0f);
            } else {
                td2Var.V3 = am.M(19.0f);
            }
        } else if (z2) {
            td2Var.V3 = am.M(17.0f);
        } else {
            td2Var.V3 = am.M(18.5f);
        }
        rg0.s(am.M(!J4 ? 1 : 0) + td2Var.U3 + (jh6.a0 ? 0 : td2Var.d7 - am.M(70.0f)), td2Var.V3, drawable5);
        drawable5.draw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ca7 ca7Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        ysb ysbVar;
        float f3;
        td2 td2Var = this.a;
        int i2 = td2Var.c6;
        tc9 tc9Var = td2Var.N;
        td2Var.C0(0);
        td2Var.x9 = false;
        td2Var.H9 = false;
        td2Var.N1 = false;
        int i3 = 52;
        if (am.R1()) {
            int R0 = am.R0();
            if (td2Var.Z6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(R0 - am.M(i3 + 50), am.M(270.0f));
            td2Var.d7 = min;
        } else {
            int parentWidth = td2Var.getParentWidth();
            if (td2Var.Z6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - am.M(i3 + 50), am.M(270.0f));
            td2Var.d7 = min;
        }
        td2Var.X6 = min - am.M(31.0f);
        int maxNameWidth = td2Var.getMaxNameWidth() - am.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = am.M(10.0f);
        }
        String format = jh6.D0().o0().format(ca7Var.k.date * 1000);
        TLRPC.MessageAction messageAction = ca7Var.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
            TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall = (TLRPC.TL_messageActionPhoneCall) messageAction;
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
            z4 = phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed;
            z3 = phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy;
            f = 31.0f;
            z2 = tL_messageActionPhoneCall.video;
            i = tL_messageActionPhoneCall.duration;
            f2 = 50.0f;
        } else {
            f = 31.0f;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                z4 = tL_messageActionConferenceCall.missed;
                z3 = !tL_messageActionConferenceCall.active;
                boolean z5 = tL_messageActionConferenceCall.video;
                f2 = 50.0f;
                int i4 = tL_messageActionConferenceCall.duration;
                arrayList = tL_messageActionConferenceCall.other_participants;
                z2 = z5;
                i = i4;
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? ca7Var.P3() ? jh6.M0(2131751785, null) : z4 ? jh6.M0(2131751789, null) : jh6.M0(2131751790, null) : ca7Var.P3() ? z4 ? z2 ? jh6.M0(2131752583, null) : jh6.M0(2131752590, null) : z2 ? jh6.M0(2131752584, null) : jh6.M0(2131752591, null) : z4 ? z2 ? jh6.M0(2131752585, null) : jh6.M0(2131752592, null) : z3 ? z2 ? jh6.M0(2131752586, null) : jh6.M0(2131752593, null) : z2 ? jh6.M0(2131752588, null) : jh6.M0(2131752595, null);
                if (i > 0) {
                    format = format + ", " + jh6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, jwb.O2, maxNameWidth, truncateAt);
                TextPaint textPaint = jwb.O2;
                int M = am.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                td2Var.n2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, jwb.S2, maxNameWidth - am.M(19.0f), truncateAt), jwb.S2, am.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                td2Var.g3 = staticLayout;
                td2Var.h3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    ysbVar = null;
                } else {
                    if (this.b == null) {
                        qd0 qd0Var = new qd0(td2Var, false);
                        this.b = qd0Var;
                        qd0Var.s = am.M(14.0f);
                        this.b.h(am.M(18.0f));
                        this.b.p = am.M(f2);
                        this.b.o = am.M(16.0f);
                        if (td2Var.N0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(ca7.B0(td2Var.S5.k)));
                    if (td2Var.S5.P3()) {
                        hashSet.add(Long.valueOf(djc.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(fi3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, li7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    ysb ysbVar2 = new ysb(jh6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = ysbVar2;
                    ysbVar = ysbVar2;
                }
                f3 = td2Var.h3 + (ysbVar != null ? 0.0f : ysbVar.c);
                if (f3 > maxNameWidth - am.M(49.0f)) {
                    int M2 = td2Var.d7 + ((int) (f3 - (maxNameWidth - am.M(49.0f))));
                    td2Var.d7 = M2;
                    td2Var.X6 = M2 - am.M(f);
                }
                td2Var.setMessageObjectInternal(ca7Var);
                int M3 = am.M(65.0f);
                int i7 = td2Var.jb;
                td2Var.u0 = M3 + i7;
                if (td2Var.I) {
                    td2Var.jb = i7 - am.M(1.0f);
                }
                tc9Var.getClass();
                if (tc9Var.p) {
                    tc9Var.o(td2Var.d7 - am.M(32.0f), 3);
                    tc9Var.n = tc9Var.m;
                    if ((td2Var.d7 - am.M(32.0f)) - tc9Var.r < f3) {
                        tc9Var.n = am.M(12.0f) + tc9Var.n;
                        tc9Var.k += -am.M(12.0f);
                    }
                    td2Var.u0 = am.M(6.0f) + tc9Var.n + td2Var.u0;
                    return;
                }
                return;
            }
            f2 = 50.0f;
            z2 = false;
            i = 0;
            z3 = false;
            z4 = false;
        }
        arrayList = null;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
        }
        if (i > 0) {
        }
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, jwb.O2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = jwb.O2;
        int M4 = am.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        td2Var.n2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, jwb.S2, maxNameWidth - am.M(19.0f), truncateAt2), jwb.S2, am.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        td2Var.g3 = staticLayout2;
        td2Var.h3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        ysbVar = null;
        f3 = td2Var.h3 + (ysbVar != null ? 0.0f : ysbVar.c);
        if (f3 > maxNameWidth - am.M(49.0f)) {
        }
        td2Var.setMessageObjectInternal(ca7Var);
        int M32 = am.M(65.0f);
        int i72 = td2Var.jb;
        td2Var.u0 = M32 + i72;
        if (td2Var.I) {
        }
        tc9Var.getClass();
        if (tc9Var.p) {
        }
    }
}
