// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.URLSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public od0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final qd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public d03 j;
    public uo8 k;
    public qn8 l;
    public go8 m;
    public go8 n;
    public int o;
    public int p;
    public int q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public long y;
    public String z;

    public wd2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new va((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            pd2 pd2Var = (pd2) arrayList.get(i2);
            int i3 = pd2Var.d;
            if (i3 > 0) {
                pd2Var.d = i3 + 1;
                i--;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0108, code lost:
    
        if (r6.length == 0) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(MotionEvent motionEvent) {
        boolean z;
        float f;
        boolean z2;
        CharacterStyle characterStyle;
        um umVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        ai9 ai9Var;
        qd2 qd2Var = this.a;
        ab6 ab6Var = qd2Var.w4;
        xd2 xd2Var = qd2Var.xb;
        if ((this.d instanceof Spannable) && qd2Var.s3 != null && qd2Var.v4 == -1 && !qd2Var.tc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (qd2Var.x4 == 1 || qd2Var.u4 != null))) {
                int x = (int) motionEvent.getX();
                int O1 = (int) qd2Var.O1(motionEvent);
                float f2 = x;
                float f3 = qd2Var.w5;
                if (f2 >= f3) {
                    float f4 = O1;
                    float f5 = qd2Var.x5;
                    if (f4 >= f5) {
                        i97 i97Var = qd2Var.s3;
                        if (f2 <= f3 + i97Var.c && f4 <= f5 + i97Var.c(xd2Var)) {
                            int i = (int) (f4 - qd2Var.x5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < qd2Var.s3.f.size() && ((h97) qd2Var.s3.f.get(i3)).r(qd2Var.s3.f, xd2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                h97 h97Var = (h97) qd2Var.s3.f.get(i2);
                                float f6 = qd2Var.w5;
                                if (h97Var.n()) {
                                    try {
                                        f = qd2Var.s3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        if4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - h97Var.r(qd2Var.s3.f, xd2Var));
                                int lineForVertical = h97Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = h97Var.n + h97Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = h97Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + h97Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bgc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, um.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof zfc) || zfc.h) && !ul.C1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof um) {
                                                um umVar2 = qd2Var.s4;
                                                if (umVar2 == null || umVar2 != characterStyle2) {
                                                    qd2Var.f3(1);
                                                    qd2Var.s4 = (um) characterStyleArr3[0];
                                                    qd2Var.x4 = 1;
                                                }
                                            } else {
                                                eb6 eb6Var = qd2Var.t4;
                                                if (eb6Var == null || eb6Var.i != characterStyle2) {
                                                    ab6Var.l(eb6Var, true);
                                                    float[] fArr = qd2.Kd;
                                                    eb6 eb6Var2 = new eb6(characterStyleArr3[0], qd2Var.fc, f7, r, 0);
                                                    qd2Var.t4 = eb6Var2;
                                                    eb6Var2.d(svb.w0(qd2Var.S5.P3() ? svb.Dc : svb.Ce, qd2Var.fc));
                                                    if (h97Var.J && (ai9Var = qd2Var.p8) != null) {
                                                        qd2Var.t4.d(svb.r1(svb.I.o() ? 0.13f : 0.1f, ai9Var.h()));
                                                    }
                                                    qd2Var.y0 = i2;
                                                    qd2Var.x0 = -1;
                                                    qd2Var.x4 = 1;
                                                    try {
                                                        ta6 b = qd2Var.t4.b();
                                                        int[] Y1 = qd2.Y1(spannable, qd2Var.t4.i);
                                                        int i6 = Y1[0];
                                                        int i7 = h97Var.n;
                                                        int i8 = i6 - i7;
                                                        Y1[0] = i8;
                                                        Y1[1] = Y1[1] - i7;
                                                        b.d(h97Var.e, i8, 0.0f);
                                                        h97Var.e.getSelectionPath(Y1[0], Y1[1], b);
                                                        if (Y1[1] >= h97Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < qd2Var.s3.f.size()) {
                                                                h97 h97Var2 = (h97) qd2Var.s3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = h97Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, bgc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        if4.g(e, z4);
                                                                        ab6Var.a(qd2Var.t4, Integer.valueOf(z4 ? 1 : 0));
                                                                        qd2Var.sc = z4;
                                                                        qd2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = h97Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                eb6 eb6Var3 = qd2Var.t4;
                                                                if (characterStyle3 != eb6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                ta6 b2 = eb6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(h97Var2.e, i5, h97Var2.r(qd2Var.s3.f, xd2Var) - h97Var.r(qd2Var.s3.f, xd2Var));
                                                                    int i12 = (Y1[z3 ? 1 : 0] + h97Var.n) - h97Var2.n;
                                                                    h97Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < h97Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    if4.g(e, z4);
                                                                    ab6Var.a(qd2Var.t4, Integer.valueOf(z4 ? 1 : 0));
                                                                    qd2Var.sc = z4;
                                                                    qd2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Y1[i5] <= h97Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                h97 h97Var3 = (h97) qd2Var.s3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = h97Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, bgc.class);
                                                                } else {
                                                                    int i16 = h97Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                eb6 eb6Var4 = qd2Var.t4;
                                                                if (characterStyle4 != eb6Var4.i) {
                                                                    break;
                                                                }
                                                                ta6 b3 = eb6Var4.b();
                                                                i13 -= h97Var3.w;
                                                                int i17 = Y1[0];
                                                                int i18 = h97Var.n;
                                                                int i19 = h97Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Y1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(h97Var3.e, i20, i13);
                                                                h97Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > h97Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    ab6Var.a(qd2Var.t4, Integer.valueOf(z4 ? 1 : 0));
                                                    qd2Var.sc = z4;
                                                    qd2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            qd2Var.sc = z4;
                                            qd2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof um) && (umVar = qd2Var.s4) == characterStyle5) {
                                            if (qd2Var.hb.C1(umVar)) {
                                                z = true;
                                                try {
                                                    qd2Var.f3(1);
                                                    qd2Var.s4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    if4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            qd2Var.f3(1);
                                            qd2Var.s4 = null;
                                        } else {
                                            eb6 eb6Var5 = qd2Var.t4;
                                            if (eb6Var5 != null && characterStyle5 == (characterStyle = eb6Var5.i)) {
                                                qd2Var.hb.K(qd2Var, characterStyle, false);
                                                qd2Var.f3(1);
                                                return true;
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                z = true;
                            }
                            return false;
                        }
                    }
                }
                qd2Var.f3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                qd2Var.u4 = null;
                qd2Var.c3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        qd2 qd2Var = this.a;
        k97 k97Var = qd2Var.S5;
        if (k97Var != null) {
            TLRPC.MessageMedia n1 = k97.n1(k97Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (qd2Var.h7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), qd2Var.h7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = qd2Var.h7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = qd2Var.Y4;
                boolean z4 = (z3 || qd2Var.Z4 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || qd2Var.Z4 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = fg6.M0(2131746852, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = fg6.M0(2131746831, null);
                        b = 83;
                    } else if (!qd2Var.l6 && z6 && ((z3 && (!this.v || this.w)) || (qd2Var.Z4 && pollResults.total_voters != 0))) {
                        charSequence = fg6.a0(null, null, 2131746780, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = fg6.a0(null, null, 2131746780, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (k97Var.M0) {
                    charSequence = ul.H2(fg6.M0(2131746786, null), false, -ul.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = ul.F2(fg6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        uo8 uo8Var = new uo8(qd2Var, qd2Var.fc);
                        this.k = uo8Var;
                        uo8Var.setCallback(qd2Var);
                        uo8Var.a.setCallback(qd2Var);
                        uo8Var.d.setCallback(qd2Var);
                    }
                    qd2Var.y2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    qd2Var.t2 = true;
                    qd2Var.x2 = b;
                    qd2Var.x0();
                }
                qd2Var.b0(z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x019b, code lost:
    
        if (r13.i != r12[r17]) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x024b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0280 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(MotionEvent motionEvent) {
        Drawable drawable;
        qd2 qd2Var;
        boolean z;
        kd2 kd2Var;
        int i;
        qn8 qn8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        qd2 qd2Var2 = this.a;
        ab6 ab6Var = qd2Var2.w4;
        int[] iArr2 = qd2Var2.M2;
        int[] iArr3 = qd2Var2.K2;
        Drawable[] drawableArr = qd2Var2.I2;
        ArrayList arrayList = qd2Var2.S4;
        k97 k97Var = qd2Var2.S5;
        int i6 = 0;
        if (k97Var.T == 0 && (((!qd2Var2.b5 && !qd2Var2.d5) || k97Var.D4()) && !arrayList.isEmpty())) {
            k97 k97Var2 = qd2Var2.S5;
            if (k97Var2.D == 17 && k97Var2.q4()) {
                int x = (int) motionEvent.getX();
                int O1 = (int) qd2Var2.O1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((qd2Var2.k5 == -1 && !qd2Var2.s5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, O1);
                        return false;
                    }
                    if (qd2Var2.v5 != -1) {
                        qd2Var2.playSoundEffect(0);
                        if (qd2Var2.S5 != null && (kd2Var = qd2Var2.hb) != null && qd2Var2.v5 == 0) {
                            kd2Var.l2(qd2Var2);
                        }
                        qd2Var2.v5 = -1;
                        h();
                        return false;
                    }
                    if (qd2Var2.A5) {
                        qd2Var2.playSoundEffect(0);
                        qd2Var2.F0();
                        qd2Var2.A5 = false;
                        h();
                        return false;
                    }
                    if (qd2Var2.s5) {
                        qd2Var2.playSoundEffect(0);
                        qd2Var2.F0();
                        qd2Var2.s5 = false;
                        qd2Var2.v5 = -1;
                        h();
                        return false;
                    }
                    eb6 eb6Var = qd2Var2.t4;
                    if (eb6Var != null) {
                        CharacterStyle characterStyle = eb6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            qd2Var2.hb.K(qd2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(qd2Var2);
                        }
                        qd2Var2.f3(4);
                        return false;
                    }
                    if (qd2Var2.k5 == -1) {
                        return false;
                    }
                    qd2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        pd2 pd2Var = (pd2) arrayList.get(qd2Var2.k5);
                        ImageReceiver imageReceiver = pd2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = pd2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = pd2Var.s.unshuffled_index;
                        kd2 kd2Var2 = qd2Var2.hb;
                        if (kd2Var2 != null) {
                            kd2Var2.m(qd2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (qd2Var2.S5.r1) {
                        Toast.makeText(qd2Var2.getContext(), fg6.M0(qd2Var2.S5.D4() ? 2131748237 : 2131748235, null), 1).show();
                    } else {
                        pd2 pd2Var2 = (pd2) arrayList.get(qd2Var2.k5);
                        TLRPC.PollAnswer pollAnswer2 = pd2Var2.s;
                        if (qd2Var2.Y4 || qd2Var2.Z4) {
                            new ArrayList().add(pollAnswer2);
                            qd2Var2.hb.r0(qd2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                qd2Var = qd2Var2;
                                qd2Var2.hb.e1(qd2Var, arrayList2, pd2Var2.j, ul.M(50.0f) + pd2Var2.a, qd2Var2.jb + pd2Var2.b);
                            } else {
                                TLRPC.Poll poll = qd2Var2.l5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = qd2Var2.k5;
                                    qd2Var2.f5 = i8;
                                    qd2Var2.b5 = true;
                                    qd2Var2.j5 = 0.0f;
                                    qd2Var2.h5 = true;
                                    qd2Var2.g5 = 360.0f;
                                    qd2Var2.i5 = false;
                                    if (pd2Var2.t != null) {
                                        qd2Var2.N3(i8, true);
                                    } else {
                                        qd2Var2.c5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        qd2Var = qd2Var2;
                                        qd2Var2.hb.e1(qd2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = qd2Var2.S5.x1.contains(pollAnswer2);
                                    k97 k97Var3 = qd2Var2.S5;
                                    if (contains) {
                                        k97Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        qd2Var2.h7[qd2Var2.k5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        k97Var3.x1.add(pollAnswer2);
                                        qd2Var2.h7[qd2Var2.k5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            qd2Var2 = qd2Var;
                        }
                    }
                    qd2Var2.k5 = -1;
                    qd2Var2.invalidate();
                    return false;
                }
                qd2Var2.k5 = -1;
                qd2Var2.s5 = false;
                qd2Var2.v5 = -1;
                qd2Var2.A5 = false;
                qd2Var2.f3(4);
                int i9 = qd2Var2.y5;
                if (i9 != -1 && qd2Var2.z5 != -1 && Math.abs(x - i9) < ul.M(20.0f) && Math.abs(O1 - qd2Var2.z5) < ul.M(20.0f)) {
                    qd2Var2.A5 = true;
                    h();
                    qd2Var2.invalidate();
                    return true;
                }
                if (qd2Var2.t5 && (i4 = qd2Var2.q5) != -1 && x >= i4 && x <= ul.M(40.0f) + i4 && O1 >= (i5 = qd2Var2.r5) && O1 <= ul.M(40.0f) + i5) {
                    qd2Var2.s5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(qd2Var2.q5 - ul.M(8.0f), qd2Var2.r5 - ul.M(8.0f), ul.M(32.0f) + qd2Var2.q5, ul.M(32.0f) + qd2Var2.r5);
                        drawableArr[0].setHotspot(x, O1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    qd2Var2.invalidate();
                    return true;
                }
                if (qd2Var2.S5.M0) {
                    h();
                    qd2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    pd2 pd2Var3 = (pd2) arrayList.get(i10);
                    int M = (pd2Var3.b + qd2Var2.jb) - ul.M(13.0f);
                    StaticLayout staticLayout = pd2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = pd2Var3.m;
                        if (f >= f2) {
                            float f3 = O1;
                            float f4 = pd2Var3.n;
                            if (f3 >= f4 && !qd2Var2.S5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = O1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= pd2Var3.p.getHeight()) {
                                    int lineForVertical = pd2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = pd2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = pd2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + pd2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) pd2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof zfc) || zfc.h) && !ul.C1())) {
                                            eb6 eb6Var2 = qd2Var2.t4;
                                            if (eb6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    if4.g(e, z2);
                                                    i3 = pd2Var3.a;
                                                    if (x >= i3) {
                                                        if (O1 > ul.M(26.0f) + M + pd2Var3.c) {
                                                        }
                                                    }
                                                    i10++;
                                                    i6 = i;
                                                    iArr3 = iArr;
                                                }
                                                try {
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    z4 = z3;
                                                    z2 = true;
                                                    if4.g(e, z2);
                                                    i3 = pd2Var3.a;
                                                    if (x >= i3) {
                                                    }
                                                    i10++;
                                                    i6 = i;
                                                    iArr3 = iArr;
                                                }
                                            } else {
                                                iArr = iArr3;
                                                z3 = z4;
                                            }
                                            ab6Var.l(eb6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            nvb nvbVar = qd2Var2.fc;
                                            float[] fArr = qd2.Kd;
                                            eb6 eb6Var3 = new eb6(clickableSpan, nvbVar, f, f3, 0);
                                            qd2Var2.t4 = eb6Var3;
                                            eb6Var3.d(svb.w0(qd2Var2.S5.P3() ? svb.Dc : svb.Ce, qd2Var2.fc));
                                            qd2Var2.x0 = i10;
                                            qd2Var2.x4 = 4;
                                            qd2Var2.v();
                                            try {
                                                ta6 b = qd2Var2.t4.b();
                                                int[] Y1 = qd2.Y1(spannable, qd2Var2.t4.i);
                                                b.d(pd2Var3.p, Y1[i], 0.0f);
                                                pd2Var3.p.getSelectionPath(Y1[i], Y1[1], b);
                                            } catch (Exception e4) {
                                                if4.g(e4, true);
                                            }
                                            ab6Var.a(qd2Var2.t4, 4);
                                            try {
                                                qd2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                if4.g(e, z2);
                                                i3 = pd2Var3.a;
                                                if (x >= i3) {
                                                }
                                                i10++;
                                                i6 = i;
                                                iArr3 = iArr;
                                            }
                                            z4 = true;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    iArr = iArr3;
                    z4 = z4;
                    i3 = pd2Var3.a;
                    if (x >= i3 && x <= (i3 + qd2Var2.d7) - ul.M(31.0f) && O1 >= M) {
                        if (O1 > ul.M(26.0f) + M + pd2Var3.c) {
                            qd2Var2.k5 = i10;
                            eo8 eo8Var = pd2Var3.x;
                            boolean z5 = (eo8Var == null || !eo8Var.h || x <= (pd2Var3.a + qd2Var2.d7) - ul.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                pd2Var3.w.setHotspot(x, O1);
                                pd2Var3.w.setState(iArr2);
                                qd2Var2.invalidate();
                            }
                            z4 = true;
                            break;
                        }
                    }
                    i10++;
                    i6 = i;
                    iArr3 = iArr;
                }
                i = i6;
                if (!z4 && this.s && (qn8Var = this.l) != null) {
                    kg0 kg0Var = qn8Var.a;
                    if (qn8Var.getBounds().contains(x, O1)) {
                        kg0Var.setHotspot(x, O1);
                        kg0Var.setState(qn8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    qd2Var2.v5 = i2;
                    if (i2 != -1) {
                        return true;
                    }
                }
                return z4;
            }
        }
        return false;
    }

    public final boolean d(MotionEvent motionEvent) {
        go8 go8Var;
        go8 go8Var2;
        qd2 qd2Var = this.a;
        k97 k97Var = qd2Var.S5;
        if (k97Var != null && k97Var.D == 17 && !k97Var.o4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int O1 = (int) qd2Var.O1(motionEvent);
            go8 go8Var3 = this.m;
            if (go8Var3 != null) {
                if (go8Var3.Y && go8Var3.a.f && go8Var3.L.e(x - go8Var3.M, O1 - go8Var3.N, action)) {
                    if (action == 0) {
                        qd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    qd2Var.f1 = true;
                    qd2Var.invalidate();
                    return true;
                }
                go8 go8Var4 = this.m;
                if ((go8Var4.Y || go8Var4.X) && go8Var4.k(x, O1, action)) {
                    qd2Var.f1 = true;
                    qd2Var.invalidate();
                    return true;
                }
            }
            if (qd2Var.S5.L0 && (go8Var2 = this.n) != null) {
                if (go8Var2.Y && go8Var2.a.f && go8Var2.L.e(x - go8Var2.M, O1 - go8Var2.N, action)) {
                    if (action == 0) {
                        qd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    qd2Var.f1 = true;
                    qd2Var.invalidate();
                    return true;
                }
                go8 go8Var5 = this.n;
                if ((go8Var5.Y || go8Var5.X) && go8Var5.k(x, O1, action)) {
                    qd2Var.f1 = true;
                    qd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                go8 go8Var6 = this.m;
                if (go8Var6 != null && go8Var6.T && go8Var6.getBounds().contains(x, O1)) {
                    this.G = (byte) -2;
                    qd2Var.invalidate();
                    return true;
                }
                if (qd2Var.S5.L0 && (go8Var = this.n) != null && go8Var.T && go8Var.getBounds().contains(x, O1)) {
                    this.G = (byte) -3;
                    qd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                qd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    go8 go8Var7 = this.m;
                    ImageReceiver imageReceiver = go8Var7.b;
                    TLRPC.MessageMedia messageMedia = go8Var7.U;
                    kd2 kd2Var = qd2Var.hb;
                    if (kd2Var != null) {
                        kd2Var.m(qd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    go8 go8Var8 = this.n;
                    ImageReceiver imageReceiver2 = go8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = go8Var8.U;
                    kd2 kd2Var2 = qd2Var.hb;
                    if (kd2Var2 != null) {
                        kd2Var2.m(qd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                qd2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i) {
        qd2 qd2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = qd2Var.h7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = qd2Var.h7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new od0(qd2Var.c6, qd2Var, ul.M(16.0f), ul.M(7.0f), ul.O(1.0f));
                return;
            }
            return;
        }
        qd2Var.h7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = qd2Var.h7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, qd2Var.fc, qd2Var);
            qd2Var.h7[i3].k(false);
            qd2Var.h7[i3].j(true);
            qd2Var.h7[i3].d(9);
            i3++;
        }
        if (this.I != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x06fb, code lost:
    
        if (r64.y != r3) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x10c7, code lost:
    
        if (r42 == false) goto L646;
     */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0cf5  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0d7e  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0e52  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0ea7  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0ec2  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x1029  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x1039  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x1066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x107d  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x108f  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x109b  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x10cb  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x10db  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x10f0  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x1100  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x111b  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x112b  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x113e  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x1146  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x116c  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x11cc  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x116f  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x112e  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x1121  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x1103  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x10f4  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x10bb  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x1092  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x1080  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x104e  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0f9f  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0e69  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0e1f  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0d76  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas) {
        int Z1;
        int Z12;
        int Z13;
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        float M;
        int i3;
        int i4;
        long j;
        int i5;
        qd2 qd2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        xd2 xd2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        float f5;
        float f6;
        ?? r12;
        float f7;
        int i10;
        int i11;
        int i12;
        float f8;
        int i13;
        long j2;
        float f9;
        int i14;
        int i15;
        int i16;
        int i17;
        float f10;
        float f11;
        j87 j87Var;
        uo8 uo8Var;
        zn znVar;
        byte[] bArr;
        TLRPC.PollAnswer pollAnswer;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        float f12;
        int i24;
        int i25;
        int i26;
        float f13;
        long j3;
        ArrayList arrayList2;
        int i27;
        int i28;
        Canvas canvas2;
        int i29;
        RectF rectF2;
        int i30;
        int i31;
        Canvas canvas3;
        int i32;
        int i33;
        int i34;
        float f14;
        int i35;
        StaticLayout staticLayout;
        TLRPC.Poll poll;
        CheckBoxBase checkBoxBase;
        eo8 eo8Var;
        CheckBoxBase checkBoxBase2;
        byte[] bArr2;
        int i36;
        TLRPC.Poll poll2;
        float f15;
        float M2;
        int extraTextX;
        float f16;
        float f17;
        Canvas canvas4 = canvas;
        qd2 qd2Var2 = this.a;
        ArrayList arrayList3 = qd2Var2.S4;
        int[] iArr2 = qd2Var2.K2;
        Drawable[] drawableArr2 = qd2Var2.I2;
        RectF rectF3 = qd2Var2.e4;
        xd2 xd2Var2 = qd2Var2.xb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (qd2Var2.S5.P3()) {
            Z1 = qd2Var2.Z1(svb.Wc);
            Z12 = qd2Var2.Z1(qd2Var2.y2() ? svb.ec : svb.jc);
            Z13 = qd2Var2.Z1(svb.Yc);
        } else {
            Z1 = qd2Var2.Z1(svb.Vc);
            Z12 = qd2Var2.Z1(qd2Var2.y2() ? svb.fe : svb.ee);
            Z13 = qd2Var2.Z1(svb.Xc);
        }
        svb.O2.setColor(Z1);
        TextPaint textPaint = svb.P2;
        textPaint.linkColor = Z13;
        textPaint.setColor(Z1);
        svb.M2.setColor(Z1);
        svb.T2.setColor(Z12);
        svb.F2.setColor(Z12);
        svb.I2.setColor(Z12);
        canvas4.save();
        int i37 = qd2Var2.S5.L0 ? this.g : 0;
        if (xd2Var2.i3) {
            float f18 = i37;
            f = ul.T1(xd2Var2.h3 ? this.g : 0.0f, f18, xd2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (xd2Var2.G2) {
            int i38 = qd2Var2.jb;
            i = Z1;
            i2 = Z12;
            f3 = 0.0f;
            canvas4.translate(0.0f, ul.W1(xd2Var2.L1, xd2Var2.H2, i38) + (-i38));
        } else {
            i = Z1;
            i2 = Z12;
            if (xd2Var2.u2) {
                float f21 = qd2Var2.jb;
                float f22 = xd2Var2.L1;
                float A = xg4.A(1.0f, f22, xd2Var2.v2, f21 * f22);
                if (qd2Var2.S5.o5()) {
                    A -= qd2Var2.jb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (xd2Var2.x0) {
            canvas4.translate(f3, xd2Var2.k0);
        }
        if (qd2Var2.S5.P3()) {
            M = ul.M(11.0f) + (qd2Var2.f7 - qd2Var2.d7);
        } else {
            M = qd2Var2.a7 ? ul.M(91.0f) : qd2Var2.Z2() ? ul.M(68.0f) : ul.M(20.0f);
        }
        boolean z = xd2Var2.x0;
        if (z) {
            M += xd2Var2.h0;
        }
        float f23 = M;
        float f24 = qd2Var2.d7;
        if (z) {
            f24 += xd2Var2.i0 - xd2Var2.h0;
        }
        float f25 = f24;
        int M3 = (int) (f23 - ul.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - ul.M(22.0f));
        if (f > ul.M(8.0f)) {
            if (qd2Var2.p8 == null) {
                qd2Var2.p8 = new ai9(qd2Var2);
            }
            RectF rectF4 = ul.P;
            rectF4.set(0.0f, ul.M(5.0f), f25 - ul.M(33.0f), f - ul.M(3.0f));
            rectF4.offset(f23 + ul.M(1.0f), ((((ul.M(10.0f) + qd2Var2.jb) + this.q) + qd2Var2.w3) + i37) - f);
            qd2Var2.p8.a(qd2Var2.S5, qd2Var2.ya, qd2Var2.za, qd2Var2.fc, 3);
            int i39 = Z13;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = M4;
            j = j4;
            int i41 = i;
            qd2Var2.p8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            qd2Var2.p8.f(canvas4, rectF4, 1.0f);
            if (qd2Var2.s3 != null) {
                int color = svb.a3.getColor();
                svb.a3.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                go8 go8Var = this.n;
                if (go8Var != null && go8Var.T) {
                    int M5 = ul.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - ul.M(8.0f)))) - this.f) - ul.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(qd2Var2.S5.O3());
                    go8 go8Var2 = this.n;
                    qd2Var2.Z1(qd2Var2.S5.O3() ? svb.Ec : svb.Ze);
                    hsb hsbVar = go8Var2.r;
                    if (hsbVar != null) {
                        hsbVar.m(i41);
                    }
                    hsb hsbVar2 = go8Var2.s;
                    if (hsbVar2 != null) {
                        hsbVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = svb.Y2.getColor();
                    svb.Y2.setColor(qd2Var2.p8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + ul.M(10.0f), rectF4.top + ul.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    svb.Y2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != qd2Var2.p8.h()) {
                            this.i = qd2Var2.p8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        qd2Var2.y5 = ((int) rectF4.right) - ul.M(16.33f);
                        qd2Var2.z5 = ul.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, qd2Var2.y5, qd2Var2.z5);
                        int A2 = iq1.A(2, qd2Var2.y5, this.h);
                        int z2 = iq1.z(2, qd2Var2.z5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A2, z2, drawable.getIntrinsicWidth() + A2, this.h.getIntrinsicHeight() + z2);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                svb.b3.setColor(svb.a3.getColor());
                svb.b3.linkColor = i39;
                float M7 = rectF4.left + ul.M(10.0f);
                qd2Var2.w5 = M7;
                float M8 = rectF4.top + ul.M(25.0f);
                qd2Var2.x5 = M8;
                i97 i97Var = qd2Var2.s3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                xd2Var = xd2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                qd2Var2.e1(M7, M8, canvas, i97Var.f, i97Var.e, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + ul.M(10.0f);
                float M10 = rectF4.top + ul.M(25.0f);
                i97 i97Var2 = qd2Var2.s3;
                qd2Var2.H0(M9, M10, canvas, i97Var2.f, qd2Var2.Ta, true, 1.0f, i97Var2.e, true);
                qd2Var = qd2Var2;
                canvas4 = canvas;
                canvas4.restore();
                svb.a3.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                xd2Var = xd2Var2;
                i = i41;
                arrayList = arrayList3;
                qd2Var = qd2Var2;
            }
        } else {
            i3 = M3;
            i4 = M4;
            j = j4;
            i5 = i37;
            qd2Var = qd2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            xd2Var = xd2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (qd2Var.n2 != null) {
            canvas4.save();
            canvas4.translate(f23 + qd2Var.getExtraTextX(), ul.M(15.0f) + qd2Var.jb + this.q + qd2Var.w3 + i5);
            int alpha = svb.O2.getAlpha();
            if (xd2Var.l3 != null) {
                svb.O2.setAlpha((int) (xd2Var.L1 * alpha));
            }
            qd2Var.n2.draw(canvas4);
            StaticLayout staticLayout2 = qd2Var.n2;
            um.drawAnimatedEmojis(canvas4, staticLayout2, qd2Var.Sa, 0.0f, null, 0.0f, 0.0f, 0.0f, xd2Var.l3 != null ? xd2Var.L1 : f4, qd2Var.K1(1, staticLayout2.getPaint().getColor()));
            if (xd2Var.l3 != null) {
                svb.O2.setAlpha(alpha);
            }
            int height = qd2Var.n2.getHeight();
            if (xd2Var.l3 != null) {
                svb.O2.setAlpha((int) ((f4 - xd2Var.L1) * alpha));
                xd2Var.l3.draw(canvas4);
                svb.O2.setAlpha(alpha);
                StaticLayout staticLayout3 = xd2Var.l3;
                um.drawAnimatedEmojis(canvas4, staticLayout3, xd2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - xd2Var.L1, qd2Var.K1(1, staticLayout3.getPaint().getColor()));
                i7 = ul.W1(xd2Var.L1, xd2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        go8 go8Var3 = this.m;
        if (go8Var3 == null || !go8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (ul.M(qd2Var.jb > 0 ? 11.0f : 5.0f) + qd2Var.jb) - ((int) f20);
            f5 = f23;
            int M12 = ul.M(2.0f) + (((int) f5) - ul.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(qd2Var.S5.O3());
            go8 go8Var4 = this.m;
            qd2Var.Z1(qd2Var.S5.O3() ? svb.Ec : svb.Ze);
            hsb hsbVar3 = go8Var4.r;
            i9 = i;
            if (hsbVar3 != null) {
                hsbVar3.m(i9);
            }
            hsb hsbVar4 = go8Var4.s;
            i8 = i6;
            if (hsbVar4 != null) {
                hsbVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = ul.M(20.0f) + i7 + qd2Var.jb + this.q + qd2Var.w3 + i5;
        if (qd2Var.g3 != null) {
            canvas4.save();
            canvas4.translate(qd2Var.i3 + f5 + qd2Var.getExtraTextX(), M13);
            qd2Var.g3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia o1 = k97.o1(qd2Var.S5.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
                if (!tL_messageMediaPoll.poll.quiz || (!(qd2Var.Y4 || qd2Var.Z4 || qd2Var.a5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    qd2Var.q5 = -1;
                } else {
                    Drawable a2 = qd2Var.a2(qd2Var.S5.P3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (qd2Var.b5) {
                        a2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        a2.setAlpha(yt7.d4);
                    }
                    qd2Var.q5 = (int) (((f26 - ul.M(23.0f)) - a2.getIntrinsicWidth()) - ul.M(8.0f));
                    qd2Var.r5 = M13 - ul.M(6.0f);
                    int x = iq1.x(2, qd2Var.q5, a2);
                    f7 = 0.3f;
                    int k = iq1.k(2, qd2Var.r5, a2);
                    i10 = 2;
                    if (qd2Var.t5) {
                        float f27 = qd2Var.u5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = lo.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (a2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (a2.getIntrinsicHeight() * f17)) / 2;
                            a2.setBounds(x - intrinsicWidth, k - intrinsicHeight, x + intrinsicWidth, k + intrinsicHeight);
                            a2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = qd2Var.u5;
                    int intrinsicWidth2 = ((int) (a2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (a2.getIntrinsicHeight() * f17)) / 2;
                    a2.setBounds(x - intrinsicWidth2, k - intrinsicHeight2, x + intrinsicWidth2, k + intrinsicHeight2);
                    a2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                qd2Var.q5 = -1;
            }
            if (this.I == null || qd2Var.l6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(qd2Var.g3.getLineLeft(0));
                int i42 = qd2Var.i3;
                if (i42 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(qd2Var.g3.getLineWidth(0))) + f5 + ul.M(7.0f) + qd2Var.getExtraTextX();
                } else {
                    if (i42 != 0) {
                        M2 = (i42 + f5) - ul.M(23.0f);
                        extraTextX = qd2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - ul.M(23.0f);
                        extraTextX = qd2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (qd2Var.e5 && this.C) {
                    od0 od0Var = this.I;
                    boolean z3 = qd2Var.d5;
                    float f28 = this.r;
                    if (z3) {
                        f28 = (f4 - f28) / f7;
                    }
                    od0Var.setAlpha((int) (t1f.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(yt7.d4);
                }
                this.I.setBounds((int) f16, M13 - ul.M(1.0f), (int) (this.I.c.d.f.a + f16), ul.M(16.0f) + (M13 - ul.M(1.0f)));
                od0 od0Var2 = this.I;
                Paint paint = qd2Var.N6.c;
                od0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((qd2Var.Z4 || qd2Var.Y4 || qd2Var.a5) && !qd2Var.b5) || (poll2 = qd2Var.l5) == null || !poll2.quiz || poll2.close_period == 0 || !qd2Var.l6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (qd2Var.l5.close_date * 1000) - ConnectionsManager.getInstance(qd2Var.c6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = ul.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(svb.T2.measureText(r6));
            this.y = max;
            if (max <= 0 && !qd2Var.Z4) {
                if (qd2Var.S5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    qd2Var.S5.w0 = 0L;
                }
                qd2Var.hb.c2();
            }
            int M14 = (qd2Var.N6.getBounds().right - this.A) - ul.M(qd2Var.S5.P3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                svb.T2.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.ha : svb.ga));
            }
            if (this.B) {
                svb.T2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, ul.M(11.0f) + M13, svb.T2);
            svb.Z1.setColor(svb.T2.getColor());
            int w = to9.w(13.0f, this.A, M14);
            int M15 = ul.M(5.1f);
            int M16 = ul.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(w - M15, M16 - M15, w + M15, M15 + M16);
                float min = (max / (Math.min(60, qd2Var.l5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, svb.Z1);
                qd2Var.o5.a(min, qd2Var.b5 ? 1.0f - this.r : 1.0f, canvas, svb.Z1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(w, M16, M15, svb.Z1);
            }
            if (max > 60000 || this.H != 0.0f) {
                svb.Z1.setAlpha((int) (this.H * 255.0f));
                float f30 = w;
                canvas4.drawLine(f30 - (ul.M(2.1f) * this.H), M16 - ul.M(7.5f), (ul.M(2.1f) * this.H) + f30, M16 - ul.M(7.5f), svb.Z1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (ul.M(3.0f) * this.H), f30, f31, svb.Z1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    qd2Var.invalidate();
                }
            }
            j2 = j;
            qd2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = qd2Var.u5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean D4 = qd2Var.S5.D4();
        TLRPC.Poll poll3 = qd2Var.l5;
        boolean z4 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z5 = (D4 && qd2Var.S5.q()) ? true : r12;
        boolean z6 = (qd2Var.Y4 && !this.w && this.v) ? true : r12;
        if (!this.C || z6) {
            f9 = 255.0f;
        } else {
            boolean z7 = qd2Var.d5;
            float f34 = this.r;
            if (z7) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i43 = (int) f9;
        int max2 = Math.max(qd2Var.U4, (int) r12);
        while (true) {
            int i44 = qd2Var.V4;
            if (i44 == i13) {
                i44 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i44, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            pd2 pd2Var = (pd2) arrayList4.get(max2);
            pd2Var.a = (int) f5;
            int i45 = pd2Var.b;
            int i46 = pd2Var.c;
            if (pd2Var.A != null) {
                i45 = ul.W1(xd2Var.L1, pd2Var.C, i45);
                i46 = ul.W1(xd2Var.L1, pd2Var.D, i46);
            }
            int i47 = i46;
            TLRPC.TodoItem todoItem = pd2Var.t;
            if ((todoItem == null || todoItem.id != qd2Var.e6) && (((bArr = qd2Var.g6) == null || Arrays.equals(pd2Var.s.option, bArr)) && ((pollAnswer = pd2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, qd2Var.f6)))) {
                canvas4.save();
                int i48 = i12;
                int r1 = svb.r1(0.12f, i48);
                if (pd2Var.v != r1) {
                    kg0 kg0Var = pd2Var.w;
                    pd2Var.v = r1;
                    i18 = i43;
                    svb.H1(kg0Var, r1, false);
                } else {
                    i18 = i43;
                }
                long j5 = j2;
                pd2Var.w.setBounds((int) (f5 - ul.M(8.0f)), (qd2Var.jb + i45) - ul.M(f8), (int) (f26 - ul.M(23.0f)), ul.M(f8) + qd2Var.jb + i45 + i47);
                pd2Var.w.draw(canvas4);
                canvas4.restore();
                eo8 eo8Var2 = pd2Var.x;
                if (eo8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    eo8Var2.setBounds(i19, (qd2Var.jb + i45) - ul.M(f8), i21, ul.M(f8) + qd2Var.jb + i45 + i47);
                    i20 = i11;
                    pd2Var.x.k(i20);
                    eo8 eo8Var3 = pd2Var.x;
                    Paint paint2 = qd2Var.N6.c;
                    eo8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                pd2Var.m = ul.M(z5 ? 48.0f : 35.0f) + f5;
                pd2Var.n = qd2Var.jb + i45;
                canvas4.translate(ul.M(z5 ? 48.0f : 35.0f) + f5, i45 + qd2Var.jb);
                if (xd2Var.x0) {
                    canvas4.translate(0.0f, xd2Var.k0);
                }
                int alpha2 = svb.P2.getAlpha();
                if (pd2Var.A != null) {
                    i22 = alpha2;
                    svb.P2.setAlpha((int) (alpha2 * xd2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (D4 && z5 && pd2Var.q != null && (checkBoxBase2 = qd2Var.h7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-ul.M(7.66f)) * progress);
                    pd2Var.n = ((-ul.M(7.66f)) * progress) + pd2Var.n;
                }
                if (max2 == qd2Var.x0 && qd2Var.w4.h(canvas4, 4)) {
                    qd2Var.invalidate();
                }
                if (pd2Var.o && (eo8Var = pd2Var.x) != null) {
                    canvas4.translate(-eo8Var.d(ul.M(7.0f)), 0.0f);
                }
                pd2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = pd2Var.p;
                qm qmVar = pd2Var.r;
                if (pd2Var.A != null) {
                    int i49 = i20;
                    f12 = xd2Var.L1;
                    i23 = i49;
                } else {
                    i23 = i20;
                    f12 = 1.0f;
                }
                i24 = max2;
                i25 = i23;
                i26 = i21;
                f13 = f5;
                int i50 = i22;
                j3 = j5;
                arrayList2 = arrayList4;
                i27 = i19;
                i28 = i18;
                um.drawAnimatedEmojis(canvas, staticLayout4, qmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, qd2Var.K1(1, staticLayout4.getPaint().getColor()));
                if (pd2Var.A != null) {
                    svb.P2.setAlpha((int) ((1.0f - xd2Var.L1) * i50));
                    pd2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = pd2Var.A;
                    um.drawAnimatedEmojis(canvas, staticLayout5, pd2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - xd2Var.L1, qd2Var.K1(1, staticLayout5.getPaint().getColor()));
                    svb.P2.setAlpha(i50);
                }
                canvas.restore();
                if (D4 && z5 && pd2Var.q != null && (checkBoxBase = qd2Var.h7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        hsb hsbVar5 = pd2Var.q;
                        hsbVar5.p = f25 - ul.M(8.0f);
                        hsbVar5.c(0.0f, (pd2Var.q.h() / f6) + (pd2Var.p.getHeight() - ul.M(6.0f)), progress2, i48, canvas);
                        i29 = i48;
                        canvas2 = canvas;
                        svb.P2.setAlpha(i50);
                        if (!D4 || ((!qd2Var.Y4 || (!this.w && this.v)) && !qd2Var.Z4 && !qd2Var.a5 && ((!this.x || (this.v && !this.w)) && (!this.C || z6)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = qd2Var.l5;
                            if (poll4 == null || !poll4.quiz) {
                                svb.S1.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.qc : svb.oe));
                            } else {
                                boolean z8 = pd2Var.l;
                                k97 k97Var = qd2Var.S5;
                                int i51 = z8 ? k97Var.P3() ? svb.fa : svb.ea : k97Var.P3() ? svb.ha : svb.ga;
                                if (!qd2Var.N6.l() || svb.f1(i51)) {
                                    svb.S1.setColor(qd2Var.Z1(i51));
                                } else {
                                    svb.S1.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.qc : svb.oe));
                                }
                            }
                            if (this.C && !z6) {
                                float f35 = i28;
                                svb.M2.setAlpha((int) ((svb.M2.getAlpha() / 255.0f) * f35));
                                svb.S1.setAlpha((int) (f35 * (svb.S1.getAlpha() / 255.0f)));
                            }
                            boolean z9 = pd2Var.i || pd2Var.k || ((poll = qd2Var.l5) != null && poll.quiz && pd2Var.l && (qd2Var.Y4 || qd2Var.Z4 || qd2Var.a5 || (this.x && (!this.v || this.w))));
                            int i52 = pd2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(t1f.b((int) Math.ceil(((pd2Var.d - i52) * this.r) + i52), 0, 100)));
                            float ceil2 = (-ul.M(6.5f)) - ((int) Math.ceil(svb.M2.measureText(format)));
                            float M17 = ul.M(14.0f);
                            if (!z9 || (staticLayout = pd2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = qd2Var.W4;
                                    canvas2.drawText(format, ceil2, M17 + f14, svb.M2);
                                    int M18 = qd2Var.d7 - ul.M(76.0f);
                                    float f36 = pd2Var.h;
                                    float f37 = ((pd2Var.g - f36) * this.r) + f36;
                                    if (z6) {
                                        int color3 = svb.S1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? ul.M(37.33f) : 0);
                                        i35 = i25;
                                        svb.S1.setColor(qo2.o(i35, (alpha3 << 4) / yt7.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - ul.M(f6), 0.0f), ul.M(6.0f) + i47, M19, ul.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, ul.M(f6), ul.M(f6), svb.S1);
                                        svb.S1.setColor(color3);
                                        rectF2.set(0.0f, ul.M(6.0f) + i47, f38, ul.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, ul.M(f6), ul.M(f6), svb.S1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z9) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - ul.M(15.5f);
                                        float centerY = rectF2.centerY() + qd2Var.W4;
                                        float M21 = ul.M(7.0f);
                                        float M22 = ul.M(z4 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = qd2Var.l5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || pd2Var.l) ? svb.K4[qd2Var.S5.P3() ? 1 : 0] : svb.L4[qd2Var.S5.P3() ? 1 : 0];
                                        mg0.u(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (qd2Var.sd == null) {
                                            Paint paint3 = new Paint(1);
                                            qd2Var.sd = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        qd2Var.sd.setColor(svb.S1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, qd2Var.sd);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, svb.M2);
                            int M182 = qd2Var.d7 - ul.M(76.0f);
                            float f362 = pd2Var.h;
                            float f372 = ((pd2Var.g - f362) * this.r) + f362;
                            if (z6) {
                            }
                            if (z9) {
                            }
                        }
                        if (!D4 || (!(qd2Var.Y4 || qd2Var.Z4 || qd2Var.a5 || (this.x && (!this.v || this.w))) || z6 || this.C)) {
                            if (qd2Var.y2()) {
                                svb.a2.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.rc : svb.pe));
                            } else {
                                svb.a2.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.sc : svb.qe));
                            }
                            if (this.C && !z6) {
                                svb.a2.setAlpha((int) ((255 - i28) * (svb.a2.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-ul.M(f6), ul.M(f8) + i47, f25 - ul.M(z5 ? 71.0f : 58.0f), ul.M(f8) + i47, svb.a2);
                            if (D4) {
                                if (qd2Var.b5) {
                                    i31 = i24;
                                    if (i31 != qd2Var.f5 || z6) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (qd2Var.S5.P3()) {
                                                svb.X1.setColor(qd2Var.Z1(qd2Var.y2() ? svb.Lb : svb.Kb));
                                            } else {
                                                svb.X1.setColor(qd2Var.Z1(qd2Var.y2() ? svb.sd : svb.rd));
                                            }
                                            if (this.C && !z6) {
                                                svb.X1.setAlpha((int) ((255 - i28) * (svb.X1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -ul.M(z5 ? 35.0f : 22.0f);
                                            float M23 = ul.M(9.0f);
                                            float M24 = ul.M(z4 ? 8.0f : 8.5f);
                                            if (z4) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, ul.M(4.0f), ul.M(4.0f), svb.X1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, svb.X1);
                                                if (!z6) {
                                                }
                                            }
                                            int M25 = ul.M(z4 ? 8.0f : 8.5f);
                                            i32 = svb.k7;
                                            if (qd2Var.S5.P3() && qd2Var.Z1(i32) == -1) {
                                                i32 = svb.rb;
                                            }
                                            qd2Var.h7[i24].h(-1, qd2Var.S5.P3() ? svb.qc : svb.oe, i32);
                                            i33 = M25 / 2;
                                            qd2Var.h7[i24].e((-ul.M(z5 ? 35.0f : 22.0f)) - i33, ul.M(9.0f) - i33, M25, M25);
                                            qd2Var.h7[i24].i(z4 ? ul.M(5.0f) : 0.0f);
                                            qd2Var.h7[i24].l(z4 ? 19.0f : 20.0f);
                                            qd2Var.h7[i24].a(canvas3);
                                            if (pd2Var.t != null && pd2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = qd2Var.h7[i24].getProgress();
                                                float T1 = ul.T1(0.5f, 1.0f, progress3);
                                                pd2Var.z.i0(ul.M(8.0f) + ((-ul.M(!z5 ? 35.0f : 22.0f)) - i33), ul.M(9.0f) - (ul.M(20.0f) / 2), ul.M(20.0f), ul.M(20.0f));
                                                ImageReceiver imageReceiver = pd2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), pd2Var.z.x(), yt7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = pd2Var.z;
                                                canvas4.scale(T1, T1, imageReceiver2.L0, imageReceiver2.s());
                                                pd2Var.z.setAlpha(progress3);
                                                pd2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-ul.M(z5 ? 35.0f : 22.0f), ul.M(9.0f), ul.M(11.0f), this.J);
                                                canvas4.restore();
                                                canvas4.restore();
                                            }
                                            canvas4 = canvas3;
                                            canvas4.restore();
                                        }
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    } else {
                                        svb.X1.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.qc : svb.oe));
                                        if (this.C && !z6) {
                                            svb.X1.setAlpha((int) ((255 - i28) * (svb.X1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-ul.M(z5 ? 35.0f : 22.0f)) - ul.M(8.5f), ul.M(9.0f) - ul.M(8.5f), ul.M(8.5f) + (-ul.M(23.0f)), ul.M(8.5f) + ul.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, qd2Var.g5, false, svb.X1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z5) {
                                if (pd2Var.i) {
                                    if (this.L == null) {
                                        Path path = new Path();
                                        this.L = path;
                                        path.moveTo(-ul.M(3.66f), ul.M(0.16f));
                                        this.L.lineTo(ul.M(-1.0f), ul.M(3.0f));
                                        this.L.lineTo(ul.M(3.66f), ul.M(-3.0f));
                                    }
                                    if (this.K == null) {
                                        Paint paint5 = new Paint(1);
                                        this.K = paint5;
                                        paint5.setStyle(Paint.Style.STROKE);
                                        this.K.setStrokeCap(Paint.Cap.ROUND);
                                        this.K.setStrokeJoin(Paint.Join.ROUND);
                                    }
                                    this.K.setStrokeWidth(ul.M(1.833f));
                                    this.K.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.qc : svb.oe));
                                    canvas4.save();
                                    canvas4.translate(-ul.M(z5 ? 35.0f : 22.0f), ul.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    svb.a2.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.qc : svb.oe));
                                    canvas4.drawCircle(-ul.M(z5 ? 35.0f : 22.0f), ul.M(9.0f), ul.M(2.5f), svb.a2);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (qd2Var.S5.P3()) {
                            }
                            if (this.C) {
                                svb.X1.setAlpha((int) ((255 - i28) * (svb.X1.getAlpha() / 255.0f)));
                            }
                            float f432 = -ul.M(z5 ? 35.0f : 22.0f);
                            float M232 = ul.M(9.0f);
                            float M242 = ul.M(z4 ? 8.0f : 8.5f);
                            if (z4) {
                            }
                            int M252 = ul.M(z4 ? 8.0f : 8.5f);
                            i32 = svb.k7;
                            if (qd2Var.S5.P3()) {
                                i32 = svb.rb;
                            }
                            qd2Var.h7[i24].h(-1, qd2Var.S5.P3() ? svb.qc : svb.oe, i32);
                            i33 = M252 / 2;
                            qd2Var.h7[i24].e((-ul.M(z5 ? 35.0f : 22.0f)) - i33, ul.M(9.0f) - i33, M252, M252);
                            qd2Var.h7[i24].i(z4 ? ul.M(5.0f) : 0.0f);
                            qd2Var.h7[i24].l(z4 ? 19.0f : 20.0f);
                            qd2Var.h7[i24].a(canvas3);
                            if (pd2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = qd2Var.h7[i24].getProgress();
                                float T12 = ul.T1(0.5f, 1.0f, progress32);
                                pd2Var.z.i0(ul.M(8.0f) + ((-ul.M(!z5 ? 35.0f : 22.0f)) - i33), ul.M(9.0f) - (ul.M(20.0f) / 2), ul.M(20.0f), ul.M(20.0f));
                                ImageReceiver imageReceiver3 = pd2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), pd2Var.z.x(), yt7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = pd2Var.z;
                                canvas4.scale(T12, T12, imageReceiver22.L0, imageReceiver22.s());
                                pd2Var.z.setAlpha(progress32);
                                pd2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-ul.M(z5 ? 35.0f : 22.0f), ul.M(9.0f), ul.M(11.0f), this.J);
                                canvas4.restore();
                                canvas4.restore();
                            }
                            canvas4 = canvas3;
                            canvas4.restore();
                        } else {
                            canvas4 = canvas;
                        }
                        rectF = rectF2;
                        canvas4.restore();
                    }
                }
                canvas2 = canvas;
                i29 = i48;
                svb.P2.setAlpha(i50);
                if (D4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (D4) {
                }
                if (qd2Var.y2()) {
                }
                if (this.C) {
                    svb.a2.setAlpha((int) ((255 - i28) * (svb.a2.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-ul.M(f6), ul.M(f8) + i47, f25 - ul.M(z5 ? 71.0f : 58.0f), ul.M(f8) + i47, svb.a2);
                if (D4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (qd2Var.S5.P3()) {
                }
                if (this.C) {
                }
                float f4322 = -ul.M(z5 ? 35.0f : 22.0f);
                float M2322 = ul.M(9.0f);
                float M2422 = ul.M(z4 ? 8.0f : 8.5f);
                if (z4) {
                }
                int M2522 = ul.M(z4 ? 8.0f : 8.5f);
                i32 = svb.k7;
                if (qd2Var.S5.P3()) {
                }
                qd2Var.h7[i24].h(-1, qd2Var.S5.P3() ? svb.qc : svb.oe, i32);
                i33 = M2522 / 2;
                qd2Var.h7[i24].e((-ul.M(z5 ? 35.0f : 22.0f)) - i33, ul.M(9.0f) - i33, M2522, M2522);
                qd2Var.h7[i24].i(z4 ? ul.M(5.0f) : 0.0f);
                qd2Var.h7[i24].l(z4 ? 19.0f : 20.0f);
                qd2Var.h7[i24].a(canvas3);
                if (pd2Var.t != null) {
                }
                canvas4 = canvas3;
                canvas4.restore();
            } else {
                i28 = i43;
                j3 = j2;
                i24 = max2;
                arrayList2 = arrayList4;
                f13 = f5;
                i30 = i10;
                i29 = i12;
                i25 = i11;
                i26 = i4;
                i27 = i3;
            }
            max2 = i24 + 1;
            i12 = i29;
            i43 = i28;
            f5 = f13;
            i3 = i27;
            i11 = i25;
            arrayList = arrayList2;
            j2 = j3;
            i4 = i26;
            i10 = i30;
            i13 = -1;
        }
        int i53 = i43;
        long j6 = j2;
        float f44 = f5;
        ArrayList arrayList5 = arrayList;
        int i54 = i10;
        int i55 = i4;
        int i56 = i3;
        if (arrayList5.isEmpty()) {
            i14 = 0;
        } else {
            pd2 pd2Var2 = (pd2) f10.g(1, arrayList5);
            int i57 = pd2Var2.b;
            int i58 = pd2Var2.c;
            if (pd2Var2.A != null) {
                i57 = ul.W1(xd2Var.L1, pd2Var2.C, i57);
                i58 = ul.W1(xd2Var.L1, pd2Var2.D, i58);
            }
            i14 = qd2Var.jb + i57 + i58;
        }
        if (this.s) {
            i15 = xd2Var.V2 ? ul.W1(xd2Var.L1, xd2Var.X2, qd2Var.P1) : qd2Var.P1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i56;
            i17 = i55;
        } else {
            int M26 = ul.M(f8) + i14;
            int M27 = ul.M(44.33f);
            qn8 qn8Var = this.l;
            TLRPC.Poll poll6 = qd2Var.l5;
            qn8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? svb.I2 : svb.F2).getColor());
            i16 = i56;
            i17 = i55;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (qd2Var.hb != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                qd2Var.hb.j1(qd2Var);
                canvas4.restore();
            }
            if ((!qd2Var.Y4 && !qd2Var.Z4 && !qd2Var.a5) || z6 || this.C) {
                int color4 = svb.a2.getColor();
                if (qd2Var.y2()) {
                    svb.a2.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.sc : svb.qe));
                } else {
                    svb.a2.setColor(qd2Var.Z1(qd2Var.S5.P3() ? svb.rc : svb.pe));
                }
                if (this.C && !z6) {
                    svb.a2.setAlpha((int) ((255 - i53) * (svb.a2.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + ul.M(35.0f)) - ul.M(f6), f45, ((f44 + ul.M(35.0f)) + f25) - ul.M(58.0f), f45, svb.a2);
                svb.a2.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        uo8 uo8Var2 = this.k;
        float b = uo8Var2 != null ? uo8Var2.b() : 0.0f;
        float f46 = (D4 || (znVar = qd2Var.B3) == null || !znVar.isVisible()) ? 0.0f : 1.0f;
        boolean z10 = qd2Var.t2;
        float f47 = z10 ? 1.0f : 0.0f;
        if (z10) {
            int M28 = ul.M((qd2Var.S5.P3() || qd2Var.E6 || qd2Var.J) ? f6 : 8.0f) + qd2Var.getCurrentBackgroundLeft();
            int M29 = ul.M(f8) + i14;
            if (qd2Var.S5.P3()) {
                svb.M2.setColor(qd2Var.Z1(svb.Ob));
            } else {
                svb.M2.setColor(qd2Var.Z1(svb.Bd));
            }
            f10 = b;
            qd2Var.L2.set(M28, M29, qd2Var.C2 + M28, ul.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i54) {
                drawable3.setBounds(M28 - ul.M(this.b ? 6.0f : 0.0f), M29, qd2Var.C2 + M28, ul.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (qd2Var.S5.T3() && (uo8Var = this.k) != null) {
                uo8Var.c(qd2Var.Z1(qd2Var.S5.P3() ? svb.Ob : svb.Bd));
                this.k.setBounds(i16, M29, i17, ul.M(44.0f) + M29);
                this.k.d((-ul.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (qd2Var.q2 != null) {
                canvas4.save();
                canvas4.translate(M28 + qd2Var.A2, ul.M(14.5f) + M29);
                qd2Var.q2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (qd2Var.A3 != null) {
                float M30 = ((1.0f - f46) * ul.M(6.0f)) + ul.M(25.0f) + i14;
                canvas4.save();
                if (xd2Var.x0) {
                    canvas4.translate(((qd2Var.getBackgroundDrawableRight() + xd2Var.i0) + (qd2Var.getBackgroundDrawableLeft() + xd2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((qd2Var.getBackgroundDrawableRight() + qd2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                qd2Var.A3.setBounds(-1, -1, 1, 1);
                zn znVar2 = qd2Var.A3;
                TLRPC.Poll poll7 = qd2Var.l5;
                znVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? svb.I2 : svb.F2).getColor());
                qd2Var.A3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (D4 || qd2Var.B3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (ul.M(3.0f) * f47) + xg4.A(1.0f, f46, ul.M(6.0f), ul.M(41.0f) + i14);
            canvas4.save();
            if (xd2Var.x0) {
                canvas4.translate(((qd2Var.getBackgroundDrawableRight() + xd2Var.i0) + (qd2Var.getBackgroundDrawableLeft() + xd2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            qd2Var.B3.setBounds(-1, -1, 1, 1);
            zn znVar3 = qd2Var.B3;
            TLRPC.Poll poll8 = qd2Var.l5;
            znVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? svb.I2 : svb.F2).getColor());
            f11 = 1.0f;
            it3.b(canvas4, qd2Var.B3, 1.0f - f10);
            canvas4.restore();
        }
        j(j6);
        canvas4.restore();
        if (f10 >= f11) {
            qd2Var.b0(true);
        }
        o89 o89Var = qd2Var.q3;
        if (o89Var != null) {
            if ((o89Var.e || o89Var.f) && (j87Var = qd2Var.N6) != null) {
                canvas4.save();
                canvas4.clipPath(j87Var.n());
                Paint paint6 = qd2Var.q3.i;
                k97 k97Var2 = qd2Var.S5;
                int Z14 = qd2Var.Z1((k97Var2 == null || !k97Var2.P3() || qd2Var.S5.t1) ? svb.Ld : svb.Rb);
                svb.j1();
                paint6.setColor(svb.r1(0.2f, Z14));
                qd2Var.q3.c(canvas4, qd2Var.n0, qd2Var.t0, j87Var.getBounds(), qd2Var.Q1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.S4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((pd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        qn8 qn8Var = this.l;
        if (qn8Var != null) {
            qn8Var.a.setState(StateSet.NOTHING);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0a18  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0a29  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0aa6  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0aae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(k97 k97Var, boolean z) {
        boolean z2;
        float f;
        String L0;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        CharSequence charSequence;
        float f2;
        boolean z8;
        boolean z9;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        xb9 xb9Var;
        int i2;
        int i3;
        boolean z10;
        int i4;
        CharSequence charSequence2;
        int i5;
        int i6;
        Object obj;
        Object obj2;
        int i7;
        pd2 pd2Var;
        Boolean bool;
        kg0 Y;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i8;
        xb9 xb9Var2;
        ArrayList arrayList3;
        Object obj3;
        Object obj4;
        int i9;
        TLRPC.PollAnswer pollAnswer;
        boolean z11;
        boolean z12;
        CharSequence charSequence4;
        byte[] bArr2;
        int i10;
        CharSequence charSequence5;
        int i11;
        pd2 pd2Var2;
        int i12;
        float f3;
        boolean z13;
        ArrayList arrayList4;
        int i13;
        boolean contains;
        int i14;
        boolean z14;
        int i15;
        int i16;
        boolean z15;
        boolean z16;
        TLRPC.Message message;
        qcc qccVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        zn znVar;
        int currentTime;
        int i17;
        TLRPC.Message message2;
        qcc qccVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i18;
        boolean z17;
        int i19;
        k97 k97Var2 = k97Var;
        qd2 qd2Var = this.a;
        xb9 xb9Var3 = qd2Var.N;
        ArrayList arrayList5 = qd2Var.S4;
        int i20 = qd2Var.c6;
        if (qd2Var.o5 == null) {
            qd2Var.o5 = new n0c();
        }
        qd2Var.a5 = false;
        qd2Var.A0(0);
        qd2Var.x9 = true;
        qd2Var.H9 = !qd2Var.w6;
        qd2Var.N1 = false;
        int min = Math.min(ul.M(500.0f), k97Var2.m1());
        qd2Var.d7 = ul.M(31.0f) + min;
        TLRPC.MessageMedia o1 = k97.o1(k97Var2.k);
        boolean z18 = o1 instanceof TLRPC.TL_messageMediaPoll;
        if (z18) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
            TLRPC.Poll poll = tL_messageMediaPoll.poll;
            boolean z19 = poll.quiz;
            z5 = poll.public_voters;
            boolean z20 = poll.multiple_choice;
            int i21 = tL_messageMediaPoll.results.total_voters;
            this.H = poll.close_date - ConnectionsManager.getInstance(i20).getCurrentTime() < 60 ? 0.0f : 1.0f;
            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
            boolean z21 = poll2.closed;
            qd2Var.Z4 = z21;
            z2 = z18;
            qd2Var.a5 = k97Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = fg6.L0(2131750648);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? fg6.L0(z23 ? 2131746120 : 2131754233) : z23 ? fg6.L0(2131746263) : fg6.L0(2131754234);
            }
            L0 = L02;
            qd2Var.l5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            qd2Var.m5 = pollResults2.results;
            qd2Var.n5 = pollResults2.total_voters;
            CharSequence charSequence6 = k97Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                k97Var2.l0();
                this.d = k97Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = qd2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = qd2Var.d7 - ul.M(38.0f);
                this.e = M2 - ul.M(18.0f);
                this.f = 0;
                TLRPC.PollResults pollResults3 = tL_messageMediaPoll.results;
                if (pollResults3 == null || pollResults3.solution_media == null) {
                    tL_textWithEntities3 = tL_textWithEntities4;
                    i18 = i21;
                    i19 = M2;
                    z17 = z19;
                    z6 = z20;
                    f = 1.0f;
                } else {
                    if (this.n == null) {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                        this.n = new go8(i20, qd2Var, qd2Var.fc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                    }
                    z17 = z19;
                    i19 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(k97Var2, tL_messageMediaPoll.results.solution_media, k97Var, i19, co8.c(-3, k97Var2.k), !z);
                    go8 go8Var = this.n;
                    if (go8Var.T) {
                        this.f = go8Var.i(i19);
                    }
                    if (qd2Var.N0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(fg6.L0(2131746121), svb.Y2, min - ul.M(30.0f), TextUtils.TruncateAt.END), svb.Y2, min - ul.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                i97 i97Var = new i97(k97Var2, this.d, svb.a3, i19 - ul.M(11.0f));
                qd2Var.s3 = i97Var;
                int M3 = ul.M(37.0f) + i97Var.b();
                int i22 = this.f;
                this.g = M3 + (i22 > 0 ? i22 + ul.M(14.0f) : 0);
                z3 = false;
                qd2Var.Ta = um.update(0, (View) qd2Var, false, qd2Var.Ta, (ArrayList<h97>) qd2Var.s3.f);
            } else {
                tL_textWithEntities3 = tL_textWithEntities4;
                i18 = i21;
                z17 = z19;
                z6 = z20;
                z3 = false;
                f = 1.0f;
            }
            tL_textWithEntities = tL_textWithEntities3;
            i = i18;
            z4 = z17;
        } else {
            z2 = z18;
            f = 1.0f;
            this.H = 1.0f;
            qd2Var.Z4 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) o1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = fg6.L0((!todoList.others_can_complete || k97Var2.A0() == uic.h(i20).e()) ? 2131748212 : 2131748332);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (k97Var2.L2 && (message2 = k97Var2.k) != null && (qccVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = qccVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        qd2Var.Y4 = k97Var2.V4();
        this.w = k97Var2.F2();
        float f4 = f;
        this.x = v1e.a(jp8.a(k97Var2), 7);
        if (qd2Var.Y4) {
            k97Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = yx3.l(new SpannableStringBuilder(tL_textWithEntities.text), svb.O2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable C5 = k97.C5(l, arrayList6, svb.O2.getFontMetricsInt(), true);
            k97.a(C5, tL_textWithEntities.entities, qd2Var.S5.P3(), false, false);
            charSequence = C5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, svb.O2, (ul.M(2.0f) + min) - (qd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        qd2Var.n2 = staticLayout;
        qd2Var.Sa = um.update(0, (View) qd2Var, false, qd2Var.Sa, staticLayout);
        StaticLayout staticLayout2 = qd2Var.n2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i23 = 0; i23 < lineCount; i23++) {
                f2 = 0.0f;
                if (qd2Var.n2.getLineLeft(i23) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, svb.T2, min, truncateAt), svb.T2, (ul.M(2.0f) + min) - (qd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        qd2Var.g3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = fg6.a0;
            if (!z8) {
                i17 = 0;
                if (z25) {
                    qd2Var.i3 = -((int) Math.ceil(qd2Var.g3.getLineLeft(0)));
                }
                qd2Var.i3 = i17;
            } else if (z25) {
                i17 = 0;
                qd2Var.i3 = i17;
            } else {
                qd2Var.i3 = (int) Math.ceil(r7 - qd2Var.g3.getLineWidth(0));
            }
        }
        int M4 = min - ul.M(k97Var2.P3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (qd2Var.l6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? svb.I2 : svb.F2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) o1;
                ellipsize = (qd2Var.S5.P3() || qd2Var.S5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? fg6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(k97.z0(tL_messageMediaToDo2))) : fg6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(k97.z0(tL_messageMediaToDo2)), ai3.k(uic.t0, qd2Var.S5.a1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? fg6.L0(2131747808) : fg6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? fg6.L0(2131747809) : fg6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!qd2Var.Z4 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) o1;
                int i24 = tL_messageMediaPoll2.poll.close_date;
                if (i24 > 0 && (currentTime = i24 - ConnectionsManager.getInstance(i20).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    d03 d03Var = this.j;
                    if (d03Var == null) {
                        d03Var = new d03(new x51((byte) 3, this, z26));
                        this.j = d03Var;
                    }
                    z9 = z5;
                    d03Var.a(currentTime);
                    zn znVar2 = qd2Var.B3;
                    if (znVar2 == null) {
                        zn znVar3 = new zn(false, true, true);
                        qd2Var.B3 = znVar3;
                        znVar3.setCallback(qd2Var);
                        znVar2 = qd2Var.B3;
                        znVar2.b = 17;
                        znVar2.N = ul.q.x;
                    }
                    znVar2.w(ul.M(11.0f));
                    qd2Var.B3.u(((z9 || z6) ? svb.I2 : svb.F2).getColor());
                    qd2Var.B3.t(fg6.M(currentTime, z26), !z, true);
                    znVar = qd2Var.A3;
                    if (znVar == null) {
                        zn znVar4 = new zn(false, true, true);
                        qd2Var.A3 = znVar4;
                        znVar4.setCallback(qd2Var);
                        znVar = qd2Var.A3;
                        znVar.b = 17;
                        znVar.N = ul.q.x;
                    }
                    znVar.w(ul.M(13.0f));
                    qd2Var.A3.u(((!z9 || z6) ? svb.I2 : svb.F2).getColor());
                    qd2Var.A3.t(ellipsize, !z, true);
                    qd2Var.z3 = null;
                }
            }
            z9 = z5;
            d03 d03Var2 = this.j;
            if (d03Var2 != null) {
                d03Var2.b();
            }
            qd2Var.B3 = null;
            znVar = qd2Var.A3;
            if (znVar == null) {
            }
            znVar.w(ul.M(13.0f));
            qd2Var.A3.u(((!z9 || z6) ? svb.I2 : svb.F2).getColor());
            qd2Var.A3.t(ellipsize, !z, true);
            qd2Var.z3 = null;
        }
        qd2Var.X2(k97Var2);
        e(z24 ? 30 : qh7.s1(i20).n4.T.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) o1).results) == null) {
            od0 od0Var = this.I;
            if (od0Var != null) {
                od0Var.d(null, false);
            }
        } else {
            od0 od0Var2 = this.I;
            if (od0Var2 != null) {
                od0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && qd2Var.b5 && qd2Var.c5) {
            try {
                qd2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = qd2Var.N0 && (qd2Var.b5 || qd2Var.d5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = qd2Var.R4;
        ArrayList arrayList8 = new ArrayList();
        if (arrayList5.isEmpty()) {
            arrayList = arrayList7;
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList(arrayList5);
            int size = arrayList5.size();
            int i25 = 0;
            while (i25 < size) {
                Object obj5 = arrayList5.get(i25);
                i25++;
                pd2 pd2Var3 = (pd2) obj5;
                pd2Var3.b();
                qd2 qd2Var2 = pd2Var3.E;
                um.release(qd2Var2, pd2Var3.r);
                pd2Var3.r = null;
                um.release(qd2Var2, pd2Var3.B);
                pd2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = qd2Var.N0 && (qd2Var.Y4 || qd2Var.Z4 || qd2Var.a5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i26 = 0; i26 < size2; i26++) {
                    pd2 pd2Var4 = (pd2) arrayList2.get(i26);
                    int i27 = pd2Var4.f;
                    pd2Var4.d = (int) Math.ceil(((pd2Var4.d - i27) * this.r) + i27);
                    float f7 = pd2Var4.h;
                    pd2Var4.g = ((pd2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            qd2Var.b5 = false;
            qd2Var.f5 = -1;
            vea B = vea.B(i20);
            k97 k97Var3 = qd2Var.S5;
            bArr = k97Var3 == null ? null : (byte[]) B.w.get("poll_" + k97Var3.E1());
        }
        int i28 = k97Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = qd2Var.n2;
        int height = i28 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i29 = 100;
        if (z2) {
            qd2Var.v1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) o1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    go8 go8Var2 = new go8(i20, qd2Var, qd2Var.fc, false);
                    this.m = go8Var2;
                    go8Var2.b.s0(qd2Var.S0);
                }
                int M5 = ((qd2Var.d7 - ul.M(13.0f)) - ul.M(2.0f)) - ul.M(2.0f);
                xb9Var = xb9Var3;
                i2 = min;
                arrayList3 = arrayList2;
                obj3 = um.class;
                obj4 = vx3.class;
                this.m.o(k97Var2, tL_messageMediaPoll3.attached_media, k97Var, M5, co8.c(-2, k97Var2.k), !z);
                go8 go8Var3 = this.m;
                if (go8Var3.T) {
                    this.o = M5;
                    int i30 = go8Var3.i(M5);
                    this.p = i30;
                    int M6 = ul.M(4.0f) + ul.M(4.0f) + i30;
                    this.q = M6;
                    height += M6;
                }
                if (qd2Var.N0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                xb9Var = xb9Var3;
                i2 = min;
                obj3 = um.class;
                obj4 = vx3.class;
            }
            u0c.b(tL_messageMediaPoll3.poll, uic.h(i20).e());
            TLRPC.Poll poll4 = tL_messageMediaPoll3.poll;
            ArrayList<TLRPC.PollAnswer> arrayList9 = poll4.shuffled_answers;
            if (arrayList9 == null) {
                arrayList9 = poll4.answers;
            }
            ArrayList<TLRPC.PollAnswer> arrayList10 = arrayList9;
            int size3 = poll4.answers.size();
            int i31 = 0;
            while (true) {
                if (i31 >= size3) {
                    break;
                }
                if (tL_messageMediaPoll3.poll.answers.get(i31).media != null) {
                    this.u = true;
                    break;
                }
                i31++;
            }
            int size4 = arrayList10.size();
            byte[] bArr3 = bArr;
            int i32 = 0;
            int i33 = 0;
            boolean z28 = false;
            int i34 = 0;
            while (i32 < size4) {
                TLRPC.PollAnswer pollAnswer2 = arrayList10.get(i32);
                int i35 = size4;
                k97 k97Var4 = qd2Var.S5;
                int i36 = i32;
                if (!k97Var4.L2 || (message = k97Var4.k) == null || (qccVar = message.translatedPoll) == null) {
                    i9 = i33;
                } else {
                    ArrayList arrayList11 = qccVar.b;
                    int size5 = arrayList11.size();
                    i9 = i33;
                    int i37 = 0;
                    while (i37 < size5) {
                        Object obj6 = arrayList11.get(i37);
                        i37++;
                        ArrayList arrayList12 = arrayList11;
                        TLRPC.PollAnswer pollAnswer3 = (TLRPC.PollAnswer) obj6;
                        int i38 = size5;
                        if (Arrays.equals(pollAnswer3.option, pollAnswer2.option)) {
                            pollAnswer = pollAnswer3;
                            z11 = true;
                            break;
                        } else {
                            size5 = i38;
                            arrayList11 = arrayList12;
                        }
                    }
                }
                pollAnswer = pollAnswer2;
                z11 = false;
                int i39 = i34;
                CharSequence n = yx3.n(new SpannableStringBuilder(pollAnswer.text.text), svb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i39);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable D5 = k97.D5(n, arrayList13, svb.P2.getFontMetricsInt(), true, 1.2f, i39);
                    z12 = z11;
                    bArr2 = bArr3;
                    i10 = 0;
                    k97.a(D5, pollAnswer.text.entities, qd2Var.S5.P3(), false, false);
                    charSequence4 = D5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                    bArr2 = bArr3;
                    i10 = 0;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    i11 = ((um[]) spannable.getSpans(i10, charSequence5.length(), obj3)).length + ((vx3[]) spannable.getSpans(i10, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    i11 = 0;
                }
                i34 = i39 + i11;
                if (arrayList != null) {
                    for (int i40 = 0; i40 < arrayList.size(); i40++) {
                        TLRPC.PollAnswer pollAnswer4 = ((pd2) arrayList.get(i40)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((pd2) arrayList.get(i40)).s.option, pollAnswer.option))) {
                            pd2Var2 = (pd2) arrayList.get(i40);
                            break;
                        }
                    }
                }
                pd2Var2 = null;
                pd2 pd2Var5 = new pd2(qd2Var);
                if (pd2Var2 != null) {
                    pd2Var5.v = pd2Var2.v;
                    pd2Var5.w = pd2Var2.w;
                    pd2Var5.x = pd2Var2.x;
                    pd2Var2.x = null;
                } else {
                    int Z1 = qd2Var.Z1(svb.i6);
                    pd2Var5.v = Z1;
                    pd2Var5.w = svb.Y(Z1, 0, 0);
                }
                if (pd2Var5.x == null) {
                    pd2Var5.x = new eo8(i20, qd2Var);
                }
                String c = co8.c(pollAnswer.unshuffled_index, k97Var2.k);
                eo8 eo8Var = pd2Var5.x;
                eo8Var.f = this.u;
                pd2 pd2Var6 = pd2Var2;
                TLRPC.PollAnswer pollAnswer5 = pollAnswer;
                byte[] bArr4 = bArr2;
                ArrayList arrayList14 = arrayList;
                ArrayList<TLRPC.PollAnswer> arrayList15 = arrayList10;
                int i41 = i9;
                Object obj7 = obj3;
                int i42 = height;
                int i43 = i20;
                boolean z29 = z12;
                Object obj8 = obj4;
                k97Var2 = k97Var;
                eo8Var.g(k97Var2, pollAnswer.media, k97Var, c, !z);
                if (qd2Var.N0) {
                    pd2Var5.a();
                }
                pd2Var5.w.setCallback(qd2Var);
                pd2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, svb.P2, i2 - ul.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                pd2Var5.p = staticLayout5;
                pd2Var5.o = false;
                pd2Var5.r = um.update(0, (View) qd2Var, false, pd2Var5.r, staticLayout5);
                pd2Var5.b = ul.M(52.0f) + i42;
                pd2Var5.c = pd2Var5.p.getHeight();
                pd2Var5.u = z29;
                if (pd2Var6 != null && pd2Var6.u != z29) {
                    StaticLayout staticLayout6 = pd2Var6.p;
                    pd2Var5.A = staticLayout6;
                    pd2Var5.B = um.update(0, (View) qd2Var, false, pd2Var5.B, staticLayout6);
                    pd2Var5.C = pd2Var6.b;
                    pd2Var5.D = pd2Var6.c;
                }
                arrayList5.add(pd2Var5);
                arrayList8.add(pd2Var5);
                int w = to9.w(26.66f, pd2Var5.c, i42);
                int lineCount2 = pd2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? pd2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && pd2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - ul.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i44 = 0;
                    while (i44 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i44);
                        int i45 = w;
                        int i46 = size6;
                        if (Arrays.equals(pd2Var5.s.option, pollAnswerVoters.option)) {
                            eo8 eo8Var2 = pd2Var5.x;
                            if (eo8Var2 != null) {
                                boolean z31 = !qd2Var.l6 && (qd2Var.Y4 || qd2Var.a5 || qd2Var.Z4 || (this.x && (!this.v || this.w)));
                                eo8Var2.E.a(z31, (pd2Var6 == null || z) ? false : true);
                                eo8 eo8Var3 = pd2Var5.x;
                                int i47 = pollAnswerVoters.voters;
                                if (pd2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                eo8Var3.j(i47, z16);
                                pd2Var5.x.i(pollAnswerVoters.recent_voters, (pd2Var6 == null || z) ? false : true);
                                float e = pd2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) ul.M(10.0f)) > e;
                                pd2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i14 = i45;
                                } else {
                                    pd2Var5.c = ul.M(22.0f) + pd2Var5.c;
                                    i14 = ul.M(22.0f) + i45;
                                }
                                z14 = true;
                            } else {
                                i14 = i45;
                                z14 = false;
                            }
                            pd2Var5.i = pollAnswerVoters.chosen;
                            int i48 = pollAnswerVoters.voters;
                            pd2Var5.j = i48;
                            pd2Var5.l = pollAnswerVoters.correct;
                            if ((qd2Var.Y4 || qd2Var.Z4 || qd2Var.a5 || (this.x && (!this.v || this.w))) && (i15 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = t1f.a(i48 / i15, f3, f4) * 100.0f;
                                i16 = (int) a;
                                pd2Var5.d = i16;
                                pd2Var5.e = a - i16;
                            } else {
                                f3 = f5;
                                pd2Var5.d = 0;
                                pd2Var5.e = f3;
                                i16 = 0;
                            }
                            if (i41 == 0) {
                                i41 = i16;
                            } else if (i16 != 0 && i41 != i16) {
                                z28 = true;
                            }
                            i29 -= i16;
                            i12 = i14;
                            z13 = z14;
                            i33 = i41;
                            if (!z13) {
                                pd2Var5.x.E.a(false, (pd2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i49 = 0;
                                while (i49 < size7) {
                                    arrayList4 = arrayList3;
                                    pd2 pd2Var7 = (pd2) arrayList4.get(i49);
                                    if (Arrays.equals(pd2Var5.s.option, pd2Var7.s.option)) {
                                        pd2Var5.f = pd2Var7.d;
                                        pd2Var5.h = pd2Var7.g;
                                        pd2Var5.k = pd2Var7.i;
                                        break;
                                    }
                                    i49++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = pd2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i13 = i36;
                                        qd2Var.f5 = i13;
                                        qd2Var.b5 = true;
                                        qd2Var.c5 = true;
                                        bArr3 = null;
                                    } else {
                                        i13 = i36;
                                    }
                                    if (qd2Var.Y4 || this.w || !this.v) {
                                        contains = qd2Var.S5.x1.contains(pd2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = qd2Var.h7;
                                        if (contains) {
                                            checkBoxBaseArr[i13].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i13].g(false, false);
                                        }
                                    } else {
                                        qd2Var.h7[i13].g(pd2Var5.i, false);
                                    }
                                    qd2Var.h7[i13].e = 0.85f;
                                    i32 = i13 + 1;
                                    arrayList3 = arrayList4;
                                    f5 = f3;
                                    size4 = i35;
                                    i20 = i43;
                                    obj3 = obj7;
                                    obj4 = obj8;
                                    arrayList = arrayList14;
                                    height = i12;
                                    arrayList10 = arrayList15;
                                    f4 = 1.0f;
                                }
                            }
                            i13 = i36;
                            bArr3 = bArr4;
                            if (qd2Var.Y4) {
                            }
                            contains = qd2Var.S5.x1.contains(pd2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = qd2Var.h7;
                            if (contains) {
                            }
                            qd2Var.h7[i13].e = 0.85f;
                            i32 = i13 + 1;
                            arrayList3 = arrayList4;
                            f5 = f3;
                            size4 = i35;
                            i20 = i43;
                            obj3 = obj7;
                            obj4 = obj8;
                            arrayList = arrayList14;
                            height = i12;
                            arrayList10 = arrayList15;
                            f4 = 1.0f;
                        } else {
                            i44++;
                            w = i45;
                            size6 = i46;
                            f4 = 1.0f;
                        }
                    }
                }
                i12 = w;
                f3 = f5;
                z13 = false;
                i33 = i41;
                if (!z13) {
                }
                if (arrayList3 != null) {
                }
                arrayList4 = arrayList3;
                if (bArr4 != null) {
                }
                i13 = i36;
                bArr3 = bArr4;
                if (qd2Var.Y4) {
                }
                contains = qd2Var.S5.x1.contains(pd2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = qd2Var.h7;
                if (contains) {
                }
                qd2Var.h7[i13].e = 0.85f;
                i32 = i13 + 1;
                arrayList3 = arrayList4;
                f5 = f3;
                size4 = i35;
                i20 = i43;
                obj3 = obj7;
                obj4 = obj8;
                arrayList = arrayList14;
                height = i12;
                arrayList10 = arrayList15;
                f4 = 1.0f;
            }
            int i50 = i20;
            ArrayList arrayList16 = arrayList;
            int i51 = height;
            kd2 kd2Var = qd2Var.hb;
            if (kd2Var == null || !kd2Var.Y() || !tL_messageMediaPoll3.poll.open_answers || qd2Var.Z4 || k97Var2.r1 || k97Var2.k3() || tL_messageMediaPoll3.poll.answers.size() >= qh7.s1(i50).n4.T.f()) {
                height = i51;
            } else {
                if (this.l == null) {
                    qn8 qn8Var = new qn8(qd2Var.getContext(), qd2Var.fc);
                    this.l = qn8Var;
                    qn8Var.setCallback(qd2Var);
                    qn8Var.a.setCallback(qd2Var);
                }
                this.s = true;
                kd2 kd2Var2 = qd2Var.hb;
                int O = kd2Var2 != null ? kd2Var2.O(qd2Var) : 0;
                boolean z33 = O > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(ul.M(44.33f), O);
                qd2Var.P1 = max;
                height = i51 + max;
            }
            int size8 = arrayList16.size();
            int i52 = 0;
            while (i52 < size8) {
                Object obj9 = arrayList16.get(i52);
                i52++;
                pd2 pd2Var8 = (pd2) obj9;
                pd2Var8.b();
                pd2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i29;
        } else {
            Object obj10 = um.class;
            Object obj11 = vx3.class;
            xb9Var = xb9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (o1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) o1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i53 = height;
                int i54 = 0;
                int i55 = 0;
                while (i54 < size9) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo3.todo.list.get(i54);
                    int i56 = i55;
                    CharSequence n2 = yx3.n(new SpannableStringBuilder(todoItem.title.text), svb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i56);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable D52 = k97.D5(n2, arrayList18, svb.P2.getFontMetricsInt(), true, 1.2f, i56);
                        i4 = 0;
                        k97.a(D52, todoItem.title.entities, qd2Var.S5.P3(), false, false);
                        charSequence2 = D52;
                    } else {
                        i4 = 0;
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i5 = size9;
                        i6 = i54;
                        obj = obj10;
                        i7 = ((um[]) spannable2.getSpans(i4, charSequence2.length(), obj)).length + ((vx3[]) spannable2.getSpans(i4, charSequence2.length(), obj2)).length;
                    } else {
                        i5 = size9;
                        i6 = i54;
                        obj = obj10;
                        obj2 = obj11;
                        i7 = 0;
                    }
                    i55 = i56 + i7;
                    if (arrayList17 != null) {
                        for (int i57 = 0; i57 < arrayList17.size(); i57++) {
                            pd2Var = (pd2) arrayList17.get(i57);
                            TLRPC.TodoItem todoItem2 = pd2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    pd2Var = null;
                    Boolean E = vea.B(i20).E(k97Var2, todoItem);
                    pd2 pd2Var9 = new pd2(qd2Var);
                    pd2Var9.q = pd2Var != null ? pd2Var.q : null;
                    if (pd2Var != null) {
                        pd2Var9.v = pd2Var.v;
                        Y = pd2Var.w;
                        pd2Var9.w = Y;
                        bool = E;
                    } else {
                        int Z12 = qd2Var.Z1(svb.i6);
                        pd2Var9.v = Z12;
                        bool = E;
                        Y = svb.Y(Z12, 0, 0);
                        pd2Var9.w = Y;
                    }
                    Y.setCallback(qd2Var);
                    if (pd2Var != null) {
                        pd2Var9.y = pd2Var.y;
                        pd2Var9.z = pd2Var.z;
                        pd2Var.y = null;
                        pd2Var.z = null;
                    }
                    if (pd2Var9.y == null) {
                        pd2Var9.y = new uc0();
                    }
                    if (pd2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(qd2Var);
                        pd2Var9.z = imageReceiver;
                        imageReceiver.q0(ul.M(20.0f));
                    }
                    if (qd2Var.N0) {
                        pd2Var9.a();
                    }
                    pd2Var9.i = false;
                    if (tL_messageMediaToDo3.completions.isEmpty()) {
                        obj10 = obj;
                    } else {
                        ArrayList<TLRPC.TodoCompletion> arrayList19 = tL_messageMediaToDo3.completions;
                        int size10 = arrayList19.size();
                        obj10 = obj;
                        int i58 = 0;
                        while (i58 < size10) {
                            TLRPC.TodoCompletion todoCompletion = arrayList19.get(i58);
                            int i59 = i58 + 1;
                            ArrayList<TLRPC.TodoCompletion> arrayList20 = arrayList19;
                            TLRPC.TodoCompletion todoCompletion2 = todoCompletion;
                            int i60 = size10;
                            if (todoCompletion2.id == todoItem.id) {
                                pd2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject b2 = qh7.s1(i20).b2(ai3.n(todoCompletion2.completed_by));
                                pd2Var9.y.k(b2);
                                pd2Var9.z.U(b2, pd2Var9.y, null);
                                pd2Var9.q = new hsb(ai3.l(b2), 12.0f);
                                break;
                            }
                            i58 = i59;
                            arrayList19 = arrayList20;
                            size10 = i60;
                        }
                    }
                    obj11 = obj2;
                    tL_messageMediaToDo = tL_messageMediaToDo3;
                    if (bool != null) {
                        pd2Var9.i = bool.booleanValue();
                    }
                    if (!pd2Var9.i || k97Var2.q()) {
                        charSequence3 = charSequence2;
                    } else {
                        boolean z34 = charSequence2 instanceof SpannableStringBuilder;
                        CharSequence charSequence7 = charSequence2;
                        if (!z34) {
                            charSequence7 = new SpannableStringBuilder(charSequence2);
                        }
                        ((SpannableStringBuilder) charSequence7).setSpan(new StrikethroughSpan(), 0, charSequence7.length(), 33);
                        charSequence3 = charSequence7;
                    }
                    pd2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, svb.P2, i2 - ul.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    pd2Var9.p = staticLayout7;
                    pd2Var9.r = um.update(0, (View) qd2Var, false, pd2Var9.r, staticLayout7);
                    pd2Var9.b = ul.M(52.0f) + i53;
                    pd2Var9.c = pd2Var9.p.getHeight();
                    pd2Var9.u = false;
                    if (pd2Var != null && pd2Var.u) {
                        StaticLayout staticLayout8 = pd2Var.p;
                        pd2Var9.A = staticLayout8;
                        pd2Var9.B = um.update(0, (View) qd2Var, false, pd2Var9.B, staticLayout8);
                        pd2Var9.C = pd2Var.b;
                        pd2Var9.D = pd2Var.c;
                    }
                    arrayList5.add(pd2Var9);
                    arrayList8.add(pd2Var9);
                    i53 = to9.w(26.66f, pd2Var9.c, i53);
                    qd2Var.h7[i6].g(pd2Var9.i, !z);
                    qd2Var.h7[i6].e = 1.0f;
                    i54 = i6 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i5;
                }
                int size11 = arrayList17.size();
                int i61 = 0;
                while (i61 < size11) {
                    Object obj12 = arrayList17.get(i61);
                    i61++;
                    pd2 pd2Var10 = (pd2) obj12;
                    ImageReceiver imageReceiver2 = pd2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.K();
                        pd2Var10.z = null;
                    }
                }
                height = i53;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = qd2Var.d7 - ul.M(76.0f);
        int size12 = arrayList5.size();
        for (int i62 = 0; i62 < size12; i62++) {
            ((pd2) arrayList5.get(i62)).g = Math.max(ul.M(5.0f) / M8, r6.d / 100.0f);
        }
        qd2Var.setMessageObjectInternal(k97Var2);
        this.b = false;
        if (!qd2Var.l6 || qd2Var.t2) {
            this.b = true;
            M = ul.M(13.0f) + height;
        } else {
            M = height - ul.M(10.0f);
        }
        int M9 = ul.M(73.0f);
        int i63 = qd2Var.jb;
        qd2Var.u0 = M9 + i63 + M;
        if (qd2Var.I) {
            qd2Var.jb = i63 - ul.M(1.0f);
        }
        qd2Var.D2 = false;
        if (z9 || z6) {
            int i64 = 0;
            int i65 = 0;
            i8 = 3;
            while (i64 < 3) {
                i65 = Math.max(i65, (int) Math.ceil(svb.M2.measureText(i64 == 0 ? fg6.L0(2131746785) : i64 == 1 ? fg6.L0(2131746831) : fg6.L0(2131747809))));
                i64++;
            }
            int extraTimeX = qd2Var.getExtraTimeX() + qd2Var.P9 + (k97Var2.P3() ? ul.M(20.0f) : 0);
            xb9Var.getClass();
            xb9Var2 = xb9Var;
            if (xb9Var2.p && !qd2Var.w2() && extraTimeX >= ((qd2Var.d7 - ul.M(76.0f)) - i65) / 2) {
                qd2Var.u0 = ul.M(18.0f) + qd2Var.u0;
                qd2Var.D2 = true;
            }
        } else {
            xb9Var2 = xb9Var;
            i8 = 3;
        }
        xb9Var2.getClass();
        if (xb9Var2.p) {
            return;
        }
        xb9Var2.o(i2, i8);
        qd2Var.u0 = to9.w(12.0f, xb9Var2.m, qd2Var.u0);
        int extraTimeX2 = qd2Var.getExtraTimeX() + qd2Var.P9 + (k97Var2.P3() ? ul.M(20.0f) : 0);
        if (qd2Var.w2() || extraTimeX2 < (qd2Var.d7 - ul.M(24.0f)) - xb9Var2.r) {
            return;
        }
        qd2Var.u0 = ul.M(16.0f) + qd2Var.u0;
        xb9Var2.k -= ul.M(16.0f);
    }

    public final void j(long j) {
        od0 od0Var;
        k97 k97Var;
        qd2 qd2Var = this.a;
        ArrayList arrayList = qd2Var.S4;
        if (qd2Var.b5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = qd2Var.j5 + j;
            qd2Var.j5 = f;
            if (f >= 500.0f) {
                qd2Var.j5 = 500.0f;
                f = 500.0f;
            }
            if (qd2Var.i5) {
                qd2Var.g5 = (ul.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                qd2Var.g5 = 4.0f - ((1.0f - ul.F.getInterpolation(f / 500.0f)) * (qd2Var.h5 ? 360 : yt7.s4));
            }
            if (qd2Var.j5 == 500.0f) {
                boolean z = qd2Var.i5;
                if (z) {
                    this.E += 270.0f;
                    qd2Var.g5 = -266.0f;
                }
                qd2Var.i5 = !z;
                if (qd2Var.h5) {
                    qd2Var.h5 = false;
                }
                qd2Var.j5 = 0.0f;
            }
            qd2Var.invalidate();
        }
        if (!qd2Var.t5 || ((k97Var = qd2Var.S5) != null && k97Var.L0)) {
            float f2 = qd2Var.u5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                qd2Var.u5 = f3;
                if (f3 < 0.0f) {
                    qd2Var.u5 = 0.0f;
                }
                qd2Var.invalidate();
            }
        } else {
            float f4 = qd2Var.u5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                qd2Var.u5 = f5;
                if (f5 > 1.0f) {
                    qd2Var.u5 = 1.0f;
                }
                qd2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = qd2Var.T4 + j;
            qd2Var.T4 = f6;
            if (f6 >= 300.0f) {
                qd2Var.T4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = ul.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                qd2Var.b5 = false;
                if (qd2Var.d5 && qd2Var.e5 && (od0Var = this.I) != null) {
                    od0Var.d(null, false);
                }
                qd2Var.d5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((pd2) arrayList.get(i)).k = false;
                }
            }
            qd2Var.invalidate();
        }
    }
}
