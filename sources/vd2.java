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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vd2 {
    public final qd2 a;
    public ld0 b;
    public hsb c;
    public int d;
    public Drawable e;

    public vd2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout;
        qd2 qd2Var = this.a;
        boolean J4 = qd2Var.S5.J4();
        k97 k97Var = qd2Var.S5;
        if (k97Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            drawable = k97Var.P3() ? svb.O4 : svb.P4;
            if (this.e == null) {
                this.e = qd2Var.getContext().getResources().getDrawable(qd2Var.S5.J4() ? R.drawable.filled_video_group : R.drawable.filled_calls_users).mutate();
            }
            int w0 = svb.w0(qd2Var.S5.P3() ? svb.Mb : svb.ud, qd2Var.fc);
            if (this.d != w0) {
                Drawable drawable3 = this.e;
                this.d = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (k97Var.P3()) {
            drawable = svb.O4;
            if (qd2Var.S5.J4()) {
                qd2Var.y2();
                drawable2 = qd2Var.a2("drawableMsgOutCallVideo");
            } else {
                drawable2 = qd2Var.a2(qd2Var.y2() ? "drawableMsgOutCallAudioSelected" : "drawableMsgOutCallAudio");
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = qd2Var.S5.k.action.reason;
            drawable = ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) ? svb.P4 : svb.Q4;
            drawable2 = qd2Var.y2() ? svb.H4[J4 ? 1 : 0] : svb.G4[J4 ? 1 : 0];
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (qd2Var.S5.P3()) {
            svb.O2.setColor(svb.w0(svb.Wc, qd2Var.fc));
            svb.S2.setColor(svb.w0(qd2Var.y2() ? svb.ec : svb.jc, qd2Var.fc));
        } else {
            svb.O2.setColor(svb.w0(svb.Vc, qd2Var.fc));
            svb.S2.setColor(svb.w0(qd2Var.y2() ? svb.fe : svb.ee, qd2Var.fc));
        }
        qd2Var.V9 = true;
        int M = qd2Var.S5.P3() ? ul.M(16.0f) + (qd2Var.f7 - qd2Var.d7) : qd2Var.Z2() ? ul.M(74.0f) : ul.M(25.0f);
        qd2Var.U3 = M;
        if (fg6.a0) {
            M = to9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i = M;
        if (qd2Var.n2 != null) {
            canvas.save();
            canvas.translate(i, ul.M(12.0f) + qd2Var.jb);
            qd2Var.n2.draw(canvas);
            canvas.restore();
        }
        if (qd2Var.g3 != null) {
            canvas.save();
            canvas.translate(ul.M(fg6.a0 ? -19.0f : 19.0f) + i, ul.M(37.0f) + qd2Var.jb);
            qd2Var.g3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            canvas.translate(ul.M(6.0f) + ul.M(fg6.a0 ? -19.0f : 19.0f) + i + qd2Var.h3, ul.M(36.0f) + qd2Var.jb);
            this.b.g(canvas);
            canvas.translate(this.b.A + ul.M(5.0f), ul.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, svb.S2.getColor(), canvas);
            canvas.restore();
        }
        mg0.s((i + ((!fg6.a0 || (staticLayout = qd2Var.g3) == null) ? 0 : staticLayout.getWidth() - drawable4.getIntrinsicWidth())) - ul.M(1.0f), ul.M(37.0f) + qd2Var.jb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = qd2Var.I2[0];
        if (drawable6 != null && qd2Var.K2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = qd2Var.F;
        boolean z2 = qd2Var.E;
        if (z) {
            if (z2) {
                qd2Var.V3 = ul.M(18.0f);
            } else {
                qd2Var.V3 = ul.M(19.0f);
            }
        } else if (z2) {
            qd2Var.V3 = ul.M(17.0f);
        } else {
            qd2Var.V3 = ul.M(18.5f);
        }
        mg0.s(ul.M(!J4 ? 1 : 0) + qd2Var.U3 + (fg6.a0 ? 0 : qd2Var.d7 - ul.M(70.0f)), qd2Var.V3, drawable5);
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
    public final void b(k97 k97Var, boolean z) {
        int min;
        float f;
        float f2;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ArrayList<TLRPC.Peer> arrayList;
        hsb hsbVar;
        float f3;
        qd2 qd2Var = this.a;
        int i2 = qd2Var.c6;
        xb9 xb9Var = qd2Var.N;
        qd2Var.A0(0);
        qd2Var.x9 = false;
        qd2Var.H9 = false;
        qd2Var.N1 = false;
        int i3 = 52;
        if (ul.Q1()) {
            int Q0 = ul.Q0();
            if (qd2Var.Z6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(Q0 - ul.M(i3 + 50), ul.M(270.0f));
            qd2Var.d7 = min;
        } else {
            int parentWidth = qd2Var.getParentWidth();
            if (qd2Var.Z6) {
                i3 = 71;
            } else if (!z) {
                i3 = 0;
            }
            min = Math.min(parentWidth - ul.M(i3 + 50), ul.M(270.0f));
            qd2Var.d7 = min;
        }
        qd2Var.X6 = min - ul.M(31.0f);
        int maxNameWidth = qd2Var.getMaxNameWidth() - ul.M(50.0f);
        if (maxNameWidth < 0) {
            maxNameWidth = ul.M(10.0f);
        }
        String format = fg6.D0().o0().format(k97Var.k.date * 1000);
        TLRPC.MessageAction messageAction = k97Var.k.action;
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
                String M0 = !(messageAction instanceof TLRPC.TL_messageActionConferenceCall) ? k97Var.P3() ? fg6.M0(2131751784, null) : z4 ? fg6.M0(2131751788, null) : fg6.M0(2131751789, null) : k97Var.P3() ? z4 ? z2 ? fg6.M0(2131752582, null) : fg6.M0(2131752589, null) : z2 ? fg6.M0(2131752583, null) : fg6.M0(2131752590, null) : z4 ? z2 ? fg6.M0(2131752584, null) : fg6.M0(2131752591, null) : z3 ? z2 ? fg6.M0(2131752585, null) : fg6.M0(2131752592, null) : z2 ? fg6.M0(2131752587, null) : fg6.M0(2131752594, null);
                if (i > 0) {
                    format = format + ", " + fg6.o(i);
                }
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(M0, svb.O2, maxNameWidth, truncateAt);
                TextPaint textPaint = svb.O2;
                int M = ul.M(2.0f) + maxNameWidth;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                qd2Var.n2 = new StaticLayout(ellipsize, textPaint, M, alignment, 1.0f, 0.0f, false);
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(format, svb.S2, maxNameWidth - ul.M(19.0f), truncateAt), svb.S2, ul.M(2.0f) + maxNameWidth, alignment, 1.0f, 0.0f, false);
                qd2Var.g3 = staticLayout;
                qd2Var.h3 = (int) staticLayout.getLineWidth(0);
                if (arrayList != null || arrayList.size() <= 0) {
                    this.c = null;
                    hsbVar = null;
                } else {
                    if (this.b == null) {
                        ld0 ld0Var = new ld0(qd2Var, false);
                        this.b = ld0Var;
                        ld0Var.s = ul.M(14.0f);
                        this.b.h(ul.M(18.0f));
                        this.b.p = ul.M(f2);
                        this.b.o = ul.M(16.0f);
                        if (qd2Var.N0) {
                            this.b.e();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(Long.valueOf(k97.B0(qd2Var.S5.k)));
                    if (qd2Var.S5.P3()) {
                        hashSet.add(Long.valueOf(uic.h(i2).e()));
                    }
                    for (int i5 = 0; i5 < Math.min(3, arrayList.size()); i5++) {
                        hashSet.add(Long.valueOf(ai3.n(arrayList.get(i5))));
                    }
                    int min2 = Math.min(3, hashSet.size());
                    this.b.i(min2);
                    Iterator it = hashSet.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        this.b.j(i6, i2, qh7.s1(i2).b2(((Long) it.next()).longValue()));
                        i6++;
                        if (i6 >= min2) {
                            break;
                        }
                    }
                    this.b.a(false, true);
                    hsb hsbVar2 = new hsb(fg6.H(',', "ConferenceCallOther", hashSet.size()), 13.0f, null);
                    this.c = hsbVar2;
                    hsbVar = hsbVar2;
                }
                f3 = qd2Var.h3 + (hsbVar != null ? 0.0f : hsbVar.c);
                if (f3 > maxNameWidth - ul.M(49.0f)) {
                    int M2 = qd2Var.d7 + ((int) (f3 - (maxNameWidth - ul.M(49.0f))));
                    qd2Var.d7 = M2;
                    qd2Var.X6 = M2 - ul.M(f);
                }
                qd2Var.setMessageObjectInternal(k97Var);
                int M3 = ul.M(65.0f);
                int i7 = qd2Var.jb;
                qd2Var.u0 = M3 + i7;
                if (qd2Var.I) {
                    qd2Var.jb = i7 - ul.M(1.0f);
                }
                xb9Var.getClass();
                if (xb9Var.p) {
                    xb9Var.o(qd2Var.d7 - ul.M(32.0f), 3);
                    xb9Var.n = xb9Var.m;
                    if ((qd2Var.d7 - ul.M(32.0f)) - xb9Var.r < f3) {
                        xb9Var.n = ul.M(12.0f) + xb9Var.n;
                        xb9Var.k += -ul.M(12.0f);
                    }
                    qd2Var.u0 = ul.M(6.0f) + xb9Var.n + qd2Var.u0;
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
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, svb.O2, maxNameWidth, truncateAt2);
        TextPaint textPaint2 = svb.O2;
        int M4 = ul.M(2.0f) + maxNameWidth;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        qd2Var.n2 = new StaticLayout(ellipsize2, textPaint2, M4, alignment2, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(TextUtils.ellipsize(format, svb.S2, maxNameWidth - ul.M(19.0f), truncateAt2), svb.S2, ul.M(2.0f) + maxNameWidth, alignment2, 1.0f, 0.0f, false);
        qd2Var.g3 = staticLayout2;
        qd2Var.h3 = (int) staticLayout2.getLineWidth(0);
        if (arrayList != null) {
        }
        this.c = null;
        hsbVar = null;
        f3 = qd2Var.h3 + (hsbVar != null ? 0.0f : hsbVar.c);
        if (f3 > maxNameWidth - ul.M(49.0f)) {
        }
        qd2Var.setMessageObjectInternal(k97Var);
        int M32 = ul.M(65.0f);
        int i72 = qd2Var.jb;
        qd2Var.u0 = M32 + i72;
        if (qd2Var.I) {
        }
        xb9Var.getClass();
        if (xb9Var.p) {
        }
    }
}
