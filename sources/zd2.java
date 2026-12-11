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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public td0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final td2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public f03 j;
    public rp8 k;
    public no8 l;
    public dp8 m;
    public dp8 n;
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

    public zd2(td2 td2Var) {
        this.a = td2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new va((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            sd2 sd2Var = (sd2) arrayList.get(i2);
            int i3 = sd2Var.d;
            if (i3 > 0) {
                sd2Var.d = i3 + 1;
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
        an anVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        ui9 ui9Var;
        td2 td2Var = this.a;
        ec6 ec6Var = td2Var.w4;
        ae2 ae2Var = td2Var.xb;
        if ((this.d instanceof Spannable) && td2Var.s3 != null && td2Var.v4 == -1 && !td2Var.tc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (td2Var.x4 == 1 || td2Var.u4 != null))) {
                int x = (int) motionEvent.getX();
                int R1 = (int) td2Var.R1(motionEvent);
                float f2 = x;
                float f3 = td2Var.w5;
                if (f2 >= f3) {
                    float f4 = R1;
                    float f5 = td2Var.x5;
                    if (f4 >= f5) {
                        aa7 aa7Var = td2Var.s3;
                        if (f2 <= f3 + aa7Var.c && f4 <= f5 + aa7Var.c(ae2Var)) {
                            int i = (int) (f4 - td2Var.x5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < td2Var.s3.f.size() && ((z97) td2Var.s3.f.get(i3)).r(td2Var.s3.f, ae2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                z97 z97Var = (z97) td2Var.s3.f.get(i2);
                                float f6 = td2Var.w5;
                                if (z97Var.n()) {
                                    try {
                                        f = td2Var.s3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        lf4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - z97Var.r(td2Var.s3.f, ae2Var));
                                int lineForVertical = z97Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = z97Var.n + z97Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = z97Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + z97Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, jgc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, an.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof hgc) || hgc.h) && !am.D1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof an) {
                                                an anVar2 = td2Var.s4;
                                                if (anVar2 == null || anVar2 != characterStyle2) {
                                                    td2Var.j3(1);
                                                    td2Var.s4 = (an) characterStyleArr3[0];
                                                    td2Var.x4 = 1;
                                                }
                                            } else {
                                                ic6 ic6Var = td2Var.t4;
                                                if (ic6Var == null || ic6Var.i != characterStyle2) {
                                                    ec6Var.l(ic6Var, true);
                                                    float[] fArr = td2.Vd;
                                                    ic6 ic6Var2 = new ic6(characterStyleArr3[0], td2Var.fc, f7, r, 0);
                                                    td2Var.t4 = ic6Var2;
                                                    ic6Var2.d(jwb.w0(td2Var.S5.P3() ? jwb.Dc : jwb.Ce, td2Var.fc));
                                                    if (z97Var.J && (ui9Var = td2Var.p8) != null) {
                                                        td2Var.t4.d(jwb.r1(jwb.I.o() ? 0.13f : 0.1f, ui9Var.h()));
                                                    }
                                                    td2Var.y0 = i2;
                                                    td2Var.x0 = -1;
                                                    td2Var.x4 = 1;
                                                    try {
                                                        xb6 b = td2Var.t4.b();
                                                        int[] b2 = td2.b2(spannable, td2Var.t4.i);
                                                        int i6 = b2[0];
                                                        int i7 = z97Var.n;
                                                        int i8 = i6 - i7;
                                                        b2[0] = i8;
                                                        b2[1] = b2[1] - i7;
                                                        b.d(z97Var.e, i8, 0.0f);
                                                        z97Var.e.getSelectionPath(b2[0], b2[1], b);
                                                        if (b2[1] >= z97Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < td2Var.s3.f.size()) {
                                                                z97 z97Var2 = (z97) td2Var.s3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = z97Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, jgc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        lf4.g(e, z4);
                                                                        ec6Var.a(td2Var.t4, Integer.valueOf(z4 ? 1 : 0));
                                                                        td2Var.sc = z4;
                                                                        td2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = z97Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                ic6 ic6Var3 = td2Var.t4;
                                                                if (characterStyle3 != ic6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                xb6 b3 = ic6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b3.d(z97Var2.e, i5, z97Var2.r(td2Var.s3.f, ae2Var) - z97Var.r(td2Var.s3.f, ae2Var));
                                                                    int i12 = (b2[z3 ? 1 : 0] + z97Var.n) - z97Var2.n;
                                                                    z97Var2.e.getSelectionPath(0, i12, b3);
                                                                    if (i12 < z97Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    lf4.g(e, z4);
                                                                    ec6Var.a(td2Var.t4, Integer.valueOf(z4 ? 1 : 0));
                                                                    td2Var.sc = z4;
                                                                    td2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (b2[i5] <= z97Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                z97 z97Var3 = (z97) td2Var.s3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = z97Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, jgc.class);
                                                                } else {
                                                                    int i16 = z97Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                ic6 ic6Var4 = td2Var.t4;
                                                                if (characterStyle4 != ic6Var4.i) {
                                                                    break;
                                                                }
                                                                xb6 b4 = ic6Var4.b();
                                                                i13 -= z97Var3.w;
                                                                int i17 = b2[0];
                                                                int i18 = z97Var.n;
                                                                int i19 = z97Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (b2[z3 ? 1 : 0] + i18) - i19;
                                                                b4.d(z97Var3.e, i20, i13);
                                                                z97Var3.e.getSelectionPath(i20, i21, b4);
                                                                if (i20 > z97Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    ec6Var.a(td2Var.t4, Integer.valueOf(z4 ? 1 : 0));
                                                    td2Var.sc = z4;
                                                    td2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            td2Var.sc = z4;
                                            td2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof an) && (anVar = td2Var.s4) == characterStyle5) {
                                            if (td2Var.hb.D1(anVar)) {
                                                z = true;
                                                try {
                                                    td2Var.j3(1);
                                                    td2Var.s4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    lf4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            td2Var.j3(1);
                                            td2Var.s4 = null;
                                        } else {
                                            ic6 ic6Var5 = td2Var.t4;
                                            if (ic6Var5 != null && characterStyle5 == (characterStyle = ic6Var5.i)) {
                                                td2Var.hb.L(td2Var, characterStyle, false);
                                                td2Var.j3(1);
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
                td2Var.j3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                td2Var.u4 = null;
                td2Var.g3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        td2 td2Var = this.a;
        ca7 ca7Var = td2Var.S5;
        if (ca7Var != null) {
            TLRPC.MessageMedia n1 = ca7.n1(ca7Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (td2Var.h7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), td2Var.h7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = td2Var.h7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = td2Var.Y4;
                boolean z4 = (z3 || td2Var.Z4 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || td2Var.Z4 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = jh6.M0(2131746835, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = jh6.M0(2131746814, null);
                        b = 83;
                    } else if (!td2Var.l6 && z6 && ((z3 && (!this.v || this.w)) || (td2Var.Z4 && pollResults.total_voters != 0))) {
                        charSequence = jh6.a0(null, null, 2131746763, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = jh6.a0(null, null, 2131746763, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (ca7Var.M0) {
                    charSequence = am.I2(jh6.M0(2131746769, null), false, -am.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = am.G2(jh6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        rp8 rp8Var = new rp8(td2Var, td2Var.fc);
                        this.k = rp8Var;
                        rp8Var.setCallback(td2Var);
                        rp8Var.a.setCallback(td2Var);
                        rp8Var.d.setCallback(td2Var);
                    }
                    td2Var.y2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    td2Var.t2 = true;
                    td2Var.x2 = b;
                    td2Var.z0();
                }
                td2Var.b0(z);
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
        td2 td2Var;
        boolean z;
        nd2 nd2Var;
        int i;
        no8 no8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        td2 td2Var2 = this.a;
        ec6 ec6Var = td2Var2.w4;
        int[] iArr2 = td2Var2.M2;
        int[] iArr3 = td2Var2.K2;
        Drawable[] drawableArr = td2Var2.I2;
        ArrayList arrayList = td2Var2.S4;
        ca7 ca7Var = td2Var2.S5;
        int i6 = 0;
        if (ca7Var.T == 0 && (((!td2Var2.b5 && !td2Var2.d5) || ca7Var.D4()) && !arrayList.isEmpty())) {
            ca7 ca7Var2 = td2Var2.S5;
            if (ca7Var2.D == 17 && ca7Var2.q4()) {
                int x = (int) motionEvent.getX();
                int R1 = (int) td2Var2.R1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((td2Var2.k5 == -1 && !td2Var2.s5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, R1);
                        return false;
                    }
                    if (td2Var2.v5 != -1) {
                        td2Var2.playSoundEffect(0);
                        if (td2Var2.S5 != null && (nd2Var = td2Var2.hb) != null && td2Var2.v5 == 0) {
                            nd2Var.m2(td2Var2);
                        }
                        td2Var2.v5 = -1;
                        h();
                        return false;
                    }
                    if (td2Var2.A5) {
                        td2Var2.playSoundEffect(0);
                        td2Var2.H0();
                        td2Var2.A5 = false;
                        h();
                        return false;
                    }
                    if (td2Var2.s5) {
                        td2Var2.playSoundEffect(0);
                        td2Var2.H0();
                        td2Var2.s5 = false;
                        td2Var2.v5 = -1;
                        h();
                        return false;
                    }
                    ic6 ic6Var = td2Var2.t4;
                    if (ic6Var != null) {
                        CharacterStyle characterStyle = ic6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            td2Var2.hb.L(td2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(td2Var2);
                        }
                        td2Var2.j3(4);
                        return false;
                    }
                    if (td2Var2.k5 == -1) {
                        return false;
                    }
                    td2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        sd2 sd2Var = (sd2) arrayList.get(td2Var2.k5);
                        ImageReceiver imageReceiver = sd2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = sd2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = sd2Var.s.unshuffled_index;
                        nd2 nd2Var2 = td2Var2.hb;
                        if (nd2Var2 != null) {
                            nd2Var2.n(td2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (td2Var2.S5.r1) {
                        Toast.makeText(td2Var2.getContext(), jh6.M0(td2Var2.S5.D4() ? 2131748220 : 2131748218, null), 1).show();
                    } else {
                        sd2 sd2Var2 = (sd2) arrayList.get(td2Var2.k5);
                        TLRPC.PollAnswer pollAnswer2 = sd2Var2.s;
                        if (td2Var2.Y4 || td2Var2.Z4) {
                            new ArrayList().add(pollAnswer2);
                            td2Var2.hb.r0(td2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                td2Var = td2Var2;
                                td2Var2.hb.f1(td2Var, arrayList2, sd2Var2.j, am.M(50.0f) + sd2Var2.a, td2Var2.jb + sd2Var2.b);
                            } else {
                                TLRPC.Poll poll = td2Var2.l5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = td2Var2.k5;
                                    td2Var2.f5 = i8;
                                    td2Var2.b5 = true;
                                    td2Var2.j5 = 0.0f;
                                    td2Var2.h5 = true;
                                    td2Var2.g5 = 360.0f;
                                    td2Var2.i5 = false;
                                    if (sd2Var2.t != null) {
                                        td2Var2.R3(i8, true);
                                    } else {
                                        td2Var2.c5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        td2Var = td2Var2;
                                        td2Var2.hb.f1(td2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = td2Var2.S5.x1.contains(pollAnswer2);
                                    ca7 ca7Var3 = td2Var2.S5;
                                    if (contains) {
                                        ca7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        td2Var2.h7[td2Var2.k5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        ca7Var3.x1.add(pollAnswer2);
                                        td2Var2.h7[td2Var2.k5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            td2Var2 = td2Var;
                        }
                    }
                    td2Var2.k5 = -1;
                    td2Var2.invalidate();
                    return false;
                }
                td2Var2.k5 = -1;
                td2Var2.s5 = false;
                td2Var2.v5 = -1;
                td2Var2.A5 = false;
                td2Var2.j3(4);
                int i9 = td2Var2.y5;
                if (i9 != -1 && td2Var2.z5 != -1 && Math.abs(x - i9) < am.M(20.0f) && Math.abs(R1 - td2Var2.z5) < am.M(20.0f)) {
                    td2Var2.A5 = true;
                    h();
                    td2Var2.invalidate();
                    return true;
                }
                if (td2Var2.t5 && (i4 = td2Var2.q5) != -1 && x >= i4 && x <= am.M(40.0f) + i4 && R1 >= (i5 = td2Var2.r5) && R1 <= am.M(40.0f) + i5) {
                    td2Var2.s5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(td2Var2.q5 - am.M(8.0f), td2Var2.r5 - am.M(8.0f), am.M(32.0f) + td2Var2.q5, am.M(32.0f) + td2Var2.r5);
                        drawableArr[0].setHotspot(x, R1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    td2Var2.invalidate();
                    return true;
                }
                if (td2Var2.S5.M0) {
                    h();
                    td2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    sd2 sd2Var3 = (sd2) arrayList.get(i10);
                    int M = (sd2Var3.b + td2Var2.jb) - am.M(13.0f);
                    StaticLayout staticLayout = sd2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = sd2Var3.m;
                        if (f >= f2) {
                            float f3 = R1;
                            float f4 = sd2Var3.n;
                            if (f3 >= f4 && !td2Var2.S5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = R1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= sd2Var3.p.getHeight()) {
                                    int lineForVertical = sd2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = sd2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = sd2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + sd2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) sd2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof hgc) || hgc.h) && !am.D1())) {
                                            ic6 ic6Var2 = td2Var2.t4;
                                            if (ic6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    lf4.g(e, z2);
                                                    i3 = sd2Var3.a;
                                                    if (x >= i3) {
                                                        if (R1 > am.M(26.0f) + M + sd2Var3.c) {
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
                                                    lf4.g(e, z2);
                                                    i3 = sd2Var3.a;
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
                                            ec6Var.l(ic6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            ewb ewbVar = td2Var2.fc;
                                            float[] fArr = td2.Vd;
                                            ic6 ic6Var3 = new ic6(clickableSpan, ewbVar, f, f3, 0);
                                            td2Var2.t4 = ic6Var3;
                                            ic6Var3.d(jwb.w0(td2Var2.S5.P3() ? jwb.Dc : jwb.Ce, td2Var2.fc));
                                            td2Var2.x0 = i10;
                                            td2Var2.x4 = 4;
                                            td2Var2.u();
                                            try {
                                                xb6 b = td2Var2.t4.b();
                                                int[] b2 = td2.b2(spannable, td2Var2.t4.i);
                                                b.d(sd2Var3.p, b2[i], 0.0f);
                                                sd2Var3.p.getSelectionPath(b2[i], b2[1], b);
                                            } catch (Exception e4) {
                                                lf4.g(e4, true);
                                            }
                                            ec6Var.a(td2Var2.t4, 4);
                                            try {
                                                td2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                lf4.g(e, z2);
                                                i3 = sd2Var3.a;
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
                    i3 = sd2Var3.a;
                    if (x >= i3 && x <= (i3 + td2Var2.d7) - am.M(31.0f) && R1 >= M) {
                        if (R1 > am.M(26.0f) + M + sd2Var3.c) {
                            td2Var2.k5 = i10;
                            bp8 bp8Var = sd2Var3.x;
                            boolean z5 = (bp8Var == null || !bp8Var.h || x <= (sd2Var3.a + td2Var2.d7) - am.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                sd2Var3.w.setHotspot(x, R1);
                                sd2Var3.w.setState(iArr2);
                                td2Var2.invalidate();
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
                if (!z4 && this.s && (no8Var = this.l) != null) {
                    pg0 pg0Var = no8Var.a;
                    if (no8Var.getBounds().contains(x, R1)) {
                        pg0Var.setHotspot(x, R1);
                        pg0Var.setState(no8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    td2Var2.v5 = i2;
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
        dp8 dp8Var;
        dp8 dp8Var2;
        td2 td2Var = this.a;
        ca7 ca7Var = td2Var.S5;
        if (ca7Var != null && ca7Var.D == 17 && !ca7Var.o4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int R1 = (int) td2Var.R1(motionEvent);
            dp8 dp8Var3 = this.m;
            if (dp8Var3 != null) {
                if (dp8Var3.Y && dp8Var3.a.f && dp8Var3.L.e(x - dp8Var3.M, R1 - dp8Var3.N, action)) {
                    if (action == 0) {
                        td2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    td2Var.f1 = true;
                    td2Var.invalidate();
                    return true;
                }
                dp8 dp8Var4 = this.m;
                if ((dp8Var4.Y || dp8Var4.X) && dp8Var4.k(x, R1, action)) {
                    td2Var.f1 = true;
                    td2Var.invalidate();
                    return true;
                }
            }
            if (td2Var.S5.L0 && (dp8Var2 = this.n) != null) {
                if (dp8Var2.Y && dp8Var2.a.f && dp8Var2.L.e(x - dp8Var2.M, R1 - dp8Var2.N, action)) {
                    if (action == 0) {
                        td2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    td2Var.f1 = true;
                    td2Var.invalidate();
                    return true;
                }
                dp8 dp8Var5 = this.n;
                if ((dp8Var5.Y || dp8Var5.X) && dp8Var5.k(x, R1, action)) {
                    td2Var.f1 = true;
                    td2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                dp8 dp8Var6 = this.m;
                if (dp8Var6 != null && dp8Var6.T && dp8Var6.getBounds().contains(x, R1)) {
                    this.G = (byte) -2;
                    td2Var.invalidate();
                    return true;
                }
                if (td2Var.S5.L0 && (dp8Var = this.n) != null && dp8Var.T && dp8Var.getBounds().contains(x, R1)) {
                    this.G = (byte) -3;
                    td2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                td2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    dp8 dp8Var7 = this.m;
                    ImageReceiver imageReceiver = dp8Var7.b;
                    TLRPC.MessageMedia messageMedia = dp8Var7.U;
                    nd2 nd2Var = td2Var.hb;
                    if (nd2Var != null) {
                        nd2Var.n(td2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    dp8 dp8Var8 = this.n;
                    ImageReceiver imageReceiver2 = dp8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = dp8Var8.U;
                    nd2 nd2Var2 = td2Var.hb;
                    if (nd2Var2 != null) {
                        nd2Var2.n(td2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                td2Var.invalidate();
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
        td2 td2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = td2Var.h7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = td2Var.h7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new td0(td2Var.c6, td2Var, am.M(16.0f), am.M(7.0f), am.O(1.0f));
                return;
            }
            return;
        }
        td2Var.h7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = td2Var.h7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, td2Var.fc, td2Var);
            td2Var.h7[i3].k(false);
            td2Var.h7[i3].j(true);
            td2Var.h7[i3].d(9);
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
        int c2;
        int c22;
        int c23;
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
        td2 td2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        ae2 ae2Var;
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
        b97 b97Var;
        rp8 rp8Var;
        ho hoVar;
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
        bp8 bp8Var;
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
        td2 td2Var2 = this.a;
        ArrayList arrayList3 = td2Var2.S4;
        int[] iArr2 = td2Var2.K2;
        Drawable[] drawableArr2 = td2Var2.I2;
        RectF rectF3 = td2Var2.e4;
        ae2 ae2Var2 = td2Var2.xb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (td2Var2.S5.P3()) {
            c2 = td2Var2.c2(jwb.Wc);
            c22 = td2Var2.c2(td2Var2.B2() ? jwb.ec : jwb.jc);
            c23 = td2Var2.c2(jwb.Yc);
        } else {
            c2 = td2Var2.c2(jwb.Vc);
            c22 = td2Var2.c2(td2Var2.B2() ? jwb.fe : jwb.ee);
            c23 = td2Var2.c2(jwb.Xc);
        }
        jwb.O2.setColor(c2);
        TextPaint textPaint = jwb.P2;
        textPaint.linkColor = c23;
        textPaint.setColor(c2);
        jwb.M2.setColor(c2);
        jwb.T2.setColor(c22);
        jwb.F2.setColor(c22);
        jwb.I2.setColor(c22);
        canvas4.save();
        int i37 = td2Var2.S5.L0 ? this.g : 0;
        if (ae2Var2.i3) {
            float f18 = i37;
            f = am.U1(ae2Var2.h3 ? this.g : 0.0f, f18, ae2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (ae2Var2.G2) {
            int i38 = td2Var2.jb;
            i = c2;
            i2 = c22;
            f3 = 0.0f;
            canvas4.translate(0.0f, am.X1(ae2Var2.L1, ae2Var2.H2, i38) + (-i38));
        } else {
            i = c2;
            i2 = c22;
            if (ae2Var2.u2) {
                float f21 = td2Var2.jb;
                float f22 = ae2Var2.L1;
                float A = ah4.A(1.0f, f22, ae2Var2.v2, f21 * f22);
                if (td2Var2.S5.p5()) {
                    A -= td2Var2.jb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (ae2Var2.x0) {
            canvas4.translate(f3, ae2Var2.k0);
        }
        if (td2Var2.S5.P3()) {
            M = am.M(11.0f) + (td2Var2.f7 - td2Var2.d7);
        } else {
            M = td2Var2.a7 ? am.M(91.0f) : td2Var2.d3() ? am.M(68.0f) : am.M(20.0f);
        }
        boolean z = ae2Var2.x0;
        if (z) {
            M += ae2Var2.h0;
        }
        float f23 = M;
        float f24 = td2Var2.d7;
        if (z) {
            f24 += ae2Var2.i0 - ae2Var2.h0;
        }
        float f25 = f24;
        int M3 = (int) (f23 - am.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - am.M(22.0f));
        if (f > am.M(8.0f)) {
            if (td2Var2.p8 == null) {
                td2Var2.p8 = new ui9(td2Var2);
            }
            RectF rectF4 = am.P;
            rectF4.set(0.0f, am.M(5.0f), f25 - am.M(33.0f), f - am.M(3.0f));
            rectF4.offset(f23 + am.M(1.0f), ((((am.M(10.0f) + td2Var2.jb) + this.q) + td2Var2.w3) + i37) - f);
            td2Var2.p8.a(td2Var2.S5, td2Var2.ya, td2Var2.za, td2Var2.fc, 3);
            int i39 = c23;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = M4;
            j = j4;
            int i41 = i;
            td2Var2.p8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            td2Var2.p8.f(canvas4, rectF4, 1.0f);
            if (td2Var2.s3 != null) {
                int color = jwb.a3.getColor();
                jwb.a3.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                dp8 dp8Var = this.n;
                if (dp8Var != null && dp8Var.T) {
                    int M5 = am.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - am.M(8.0f)))) - this.f) - am.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(td2Var2.S5.O3());
                    dp8 dp8Var2 = this.n;
                    td2Var2.c2(td2Var2.S5.O3() ? jwb.Ec : jwb.Ze);
                    ysb ysbVar = dp8Var2.r;
                    if (ysbVar != null) {
                        ysbVar.m(i41);
                    }
                    ysb ysbVar2 = dp8Var2.s;
                    if (ysbVar2 != null) {
                        ysbVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = jwb.Y2.getColor();
                    jwb.Y2.setColor(td2Var2.p8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + am.M(10.0f), rectF4.top + am.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    jwb.Y2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != td2Var2.p8.h()) {
                            this.i = td2Var2.p8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        td2Var2.y5 = ((int) rectF4.right) - am.M(16.33f);
                        td2Var2.z5 = am.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, td2Var2.y5, td2Var2.z5);
                        int A2 = kq1.A(2, td2Var2.y5, this.h);
                        int z2 = kq1.z(2, td2Var2.z5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A2, z2, drawable.getIntrinsicWidth() + A2, this.h.getIntrinsicHeight() + z2);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                jwb.b3.setColor(jwb.a3.getColor());
                jwb.b3.linkColor = i39;
                float M7 = rectF4.left + am.M(10.0f);
                td2Var2.w5 = M7;
                float M8 = rectF4.top + am.M(25.0f);
                td2Var2.x5 = M8;
                aa7 aa7Var = td2Var2.s3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                ae2Var = ae2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                td2Var2.g1(M7, M8, canvas, aa7Var.f, aa7Var.e, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + am.M(10.0f);
                float M10 = rectF4.top + am.M(25.0f);
                aa7 aa7Var2 = td2Var2.s3;
                td2Var2.J0(M9, M10, canvas, aa7Var2.f, td2Var2.Ta, true, 1.0f, aa7Var2.e, true);
                td2Var = td2Var2;
                canvas4 = canvas;
                canvas4.restore();
                jwb.a3.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                ae2Var = ae2Var2;
                i = i41;
                arrayList = arrayList3;
                td2Var = td2Var2;
            }
        } else {
            i3 = M3;
            i4 = M4;
            j = j4;
            i5 = i37;
            td2Var = td2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            ae2Var = ae2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (td2Var.n2 != null) {
            canvas4.save();
            canvas4.translate(f23 + td2Var.getExtraTextX(), am.M(15.0f) + td2Var.jb + this.q + td2Var.w3 + i5);
            int alpha = jwb.O2.getAlpha();
            if (ae2Var.l3 != null) {
                jwb.O2.setAlpha((int) (ae2Var.L1 * alpha));
            }
            td2Var.n2.draw(canvas4);
            StaticLayout staticLayout2 = td2Var.n2;
            an.drawAnimatedEmojis(canvas4, staticLayout2, td2Var.Sa, 0.0f, null, 0.0f, 0.0f, 0.0f, ae2Var.l3 != null ? ae2Var.L1 : f4, td2Var.N1(1, staticLayout2.getPaint().getColor()));
            if (ae2Var.l3 != null) {
                jwb.O2.setAlpha(alpha);
            }
            int height = td2Var.n2.getHeight();
            if (ae2Var.l3 != null) {
                jwb.O2.setAlpha((int) ((f4 - ae2Var.L1) * alpha));
                ae2Var.l3.draw(canvas4);
                jwb.O2.setAlpha(alpha);
                StaticLayout staticLayout3 = ae2Var.l3;
                an.drawAnimatedEmojis(canvas4, staticLayout3, ae2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - ae2Var.L1, td2Var.N1(1, staticLayout3.getPaint().getColor()));
                i7 = am.X1(ae2Var.L1, ae2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        dp8 dp8Var3 = this.m;
        if (dp8Var3 == null || !dp8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (am.M(td2Var.jb > 0 ? 11.0f : 5.0f) + td2Var.jb) - ((int) f20);
            f5 = f23;
            int M12 = am.M(2.0f) + (((int) f5) - am.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(td2Var.S5.O3());
            dp8 dp8Var4 = this.m;
            td2Var.c2(td2Var.S5.O3() ? jwb.Ec : jwb.Ze);
            ysb ysbVar3 = dp8Var4.r;
            i9 = i;
            if (ysbVar3 != null) {
                ysbVar3.m(i9);
            }
            ysb ysbVar4 = dp8Var4.s;
            i8 = i6;
            if (ysbVar4 != null) {
                ysbVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = am.M(20.0f) + i7 + td2Var.jb + this.q + td2Var.w3 + i5;
        if (td2Var.g3 != null) {
            canvas4.save();
            canvas4.translate(td2Var.i3 + f5 + td2Var.getExtraTextX(), M13);
            td2Var.g3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia o1 = ca7.o1(td2Var.S5.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
                if (!tL_messageMediaPoll.poll.quiz || (!(td2Var.Y4 || td2Var.Z4 || td2Var.a5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    td2Var.q5 = -1;
                } else {
                    Drawable d2 = td2Var.d2(td2Var.S5.P3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (td2Var.b5) {
                        d2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        d2.setAlpha(ru7.d4);
                    }
                    td2Var.q5 = (int) (((f26 - am.M(23.0f)) - d2.getIntrinsicWidth()) - am.M(8.0f));
                    td2Var.r5 = M13 - am.M(6.0f);
                    int x = kq1.x(2, td2Var.q5, d2);
                    f7 = 0.3f;
                    int k = kq1.k(2, td2Var.r5, d2);
                    i10 = 2;
                    if (td2Var.t5) {
                        float f27 = td2Var.u5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = so.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (d2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (d2.getIntrinsicHeight() * f17)) / 2;
                            d2.setBounds(x - intrinsicWidth, k - intrinsicHeight, x + intrinsicWidth, k + intrinsicHeight);
                            d2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = td2Var.u5;
                    int intrinsicWidth2 = ((int) (d2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (d2.getIntrinsicHeight() * f17)) / 2;
                    d2.setBounds(x - intrinsicWidth2, k - intrinsicHeight2, x + intrinsicWidth2, k + intrinsicHeight2);
                    d2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                td2Var.q5 = -1;
            }
            if (this.I == null || td2Var.l6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(td2Var.g3.getLineLeft(0));
                int i42 = td2Var.i3;
                if (i42 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(td2Var.g3.getLineWidth(0))) + f5 + am.M(7.0f) + td2Var.getExtraTextX();
                } else {
                    if (i42 != 0) {
                        M2 = (i42 + f5) - am.M(23.0f);
                        extraTextX = td2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - am.M(23.0f);
                        extraTextX = td2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (td2Var.e5 && this.C) {
                    td0 td0Var = this.I;
                    boolean z3 = td2Var.d5;
                    float f28 = this.r;
                    if (z3) {
                        f28 = (f4 - f28) / f7;
                    }
                    td0Var.setAlpha((int) (i2f.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(ru7.d4);
                }
                this.I.setBounds((int) f16, M13 - am.M(1.0f), (int) (this.I.c.d.f.a + f16), am.M(16.0f) + (M13 - am.M(1.0f)));
                td0 td0Var2 = this.I;
                Paint paint = td2Var.N6.c;
                td0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((td2Var.Z4 || td2Var.Y4 || td2Var.a5) && !td2Var.b5) || (poll2 = td2Var.l5) == null || !poll2.quiz || poll2.close_period == 0 || !td2Var.l6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (td2Var.l5.close_date * 1000) - ConnectionsManager.getInstance(td2Var.c6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = am.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(jwb.T2.measureText(r6));
            this.y = max;
            if (max <= 0 && !td2Var.Z4) {
                if (td2Var.S5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    td2Var.S5.w0 = 0L;
                }
                td2Var.hb.d2();
            }
            int M14 = (td2Var.N6.getBounds().right - this.A) - am.M(td2Var.S5.P3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                jwb.T2.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.ha : jwb.ga));
            }
            if (this.B) {
                jwb.T2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, am.M(11.0f) + M13, jwb.T2);
            jwb.Z1.setColor(jwb.T2.getColor());
            int w = gp9.w(13.0f, this.A, M14);
            int M15 = am.M(5.1f);
            int M16 = am.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(w - M15, M16 - M15, w + M15, M15 + M16);
                float min = (max / (Math.min(60, td2Var.l5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, jwb.Z1);
                td2Var.o5.a(min, td2Var.b5 ? 1.0f - this.r : 1.0f, canvas, jwb.Z1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(w, M16, M15, jwb.Z1);
            }
            if (max > 60000 || this.H != 0.0f) {
                jwb.Z1.setAlpha((int) (this.H * 255.0f));
                float f30 = w;
                canvas4.drawLine(f30 - (am.M(2.1f) * this.H), M16 - am.M(7.5f), (am.M(2.1f) * this.H) + f30, M16 - am.M(7.5f), jwb.Z1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (am.M(3.0f) * this.H), f30, f31, jwb.Z1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    td2Var.invalidate();
                }
            }
            j2 = j;
            td2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = td2Var.u5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean D4 = td2Var.S5.D4();
        TLRPC.Poll poll3 = td2Var.l5;
        boolean z4 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z5 = (D4 && td2Var.S5.q()) ? true : r12;
        boolean z6 = (td2Var.Y4 && !this.w && this.v) ? true : r12;
        if (!this.C || z6) {
            f9 = 255.0f;
        } else {
            boolean z7 = td2Var.d5;
            float f34 = this.r;
            if (z7) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i43 = (int) f9;
        int max2 = Math.max(td2Var.U4, (int) r12);
        while (true) {
            int i44 = td2Var.V4;
            if (i44 == i13) {
                i44 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i44, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            sd2 sd2Var = (sd2) arrayList4.get(max2);
            sd2Var.a = (int) f5;
            int i45 = sd2Var.b;
            int i46 = sd2Var.c;
            if (sd2Var.A != null) {
                i45 = am.X1(ae2Var.L1, sd2Var.C, i45);
                i46 = am.X1(ae2Var.L1, sd2Var.D, i46);
            }
            int i47 = i46;
            TLRPC.TodoItem todoItem = sd2Var.t;
            if ((todoItem == null || todoItem.id != td2Var.e6) && (((bArr = td2Var.g6) == null || Arrays.equals(sd2Var.s.option, bArr)) && ((pollAnswer = sd2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, td2Var.f6)))) {
                canvas4.save();
                int i48 = i12;
                int r1 = jwb.r1(0.12f, i48);
                if (sd2Var.v != r1) {
                    pg0 pg0Var = sd2Var.w;
                    sd2Var.v = r1;
                    i18 = i43;
                    jwb.H1(pg0Var, r1, false);
                } else {
                    i18 = i43;
                }
                long j5 = j2;
                sd2Var.w.setBounds((int) (f5 - am.M(8.0f)), (td2Var.jb + i45) - am.M(f8), (int) (f26 - am.M(23.0f)), am.M(f8) + td2Var.jb + i45 + i47);
                sd2Var.w.draw(canvas4);
                canvas4.restore();
                bp8 bp8Var2 = sd2Var.x;
                if (bp8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    bp8Var2.setBounds(i19, (td2Var.jb + i45) - am.M(f8), i21, am.M(f8) + td2Var.jb + i45 + i47);
                    i20 = i11;
                    sd2Var.x.k(i20);
                    bp8 bp8Var3 = sd2Var.x;
                    Paint paint2 = td2Var.N6.c;
                    bp8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                sd2Var.m = am.M(z5 ? 48.0f : 35.0f) + f5;
                sd2Var.n = td2Var.jb + i45;
                canvas4.translate(am.M(z5 ? 48.0f : 35.0f) + f5, i45 + td2Var.jb);
                if (ae2Var.x0) {
                    canvas4.translate(0.0f, ae2Var.k0);
                }
                int alpha2 = jwb.P2.getAlpha();
                if (sd2Var.A != null) {
                    i22 = alpha2;
                    jwb.P2.setAlpha((int) (alpha2 * ae2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (D4 && z5 && sd2Var.q != null && (checkBoxBase2 = td2Var.h7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-am.M(7.66f)) * progress);
                    sd2Var.n = ((-am.M(7.66f)) * progress) + sd2Var.n;
                }
                if (max2 == td2Var.x0 && td2Var.w4.h(canvas4, 4)) {
                    td2Var.invalidate();
                }
                if (sd2Var.o && (bp8Var = sd2Var.x) != null) {
                    canvas4.translate(-bp8Var.d(am.M(7.0f)), 0.0f);
                }
                sd2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = sd2Var.p;
                wm wmVar = sd2Var.r;
                if (sd2Var.A != null) {
                    int i49 = i20;
                    f12 = ae2Var.L1;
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
                an.drawAnimatedEmojis(canvas, staticLayout4, wmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, td2Var.N1(1, staticLayout4.getPaint().getColor()));
                if (sd2Var.A != null) {
                    jwb.P2.setAlpha((int) ((1.0f - ae2Var.L1) * i50));
                    sd2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = sd2Var.A;
                    an.drawAnimatedEmojis(canvas, staticLayout5, sd2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - ae2Var.L1, td2Var.N1(1, staticLayout5.getPaint().getColor()));
                    jwb.P2.setAlpha(i50);
                }
                canvas.restore();
                if (D4 && z5 && sd2Var.q != null && (checkBoxBase = td2Var.h7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        ysb ysbVar5 = sd2Var.q;
                        ysbVar5.p = f25 - am.M(8.0f);
                        ysbVar5.c(0.0f, (sd2Var.q.h() / f6) + (sd2Var.p.getHeight() - am.M(6.0f)), progress2, i48, canvas);
                        i29 = i48;
                        canvas2 = canvas;
                        jwb.P2.setAlpha(i50);
                        if (!D4 || ((!td2Var.Y4 || (!this.w && this.v)) && !td2Var.Z4 && !td2Var.a5 && ((!this.x || (this.v && !this.w)) && (!this.C || z6)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = td2Var.l5;
                            if (poll4 == null || !poll4.quiz) {
                                jwb.S1.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.qc : jwb.oe));
                            } else {
                                boolean z8 = sd2Var.l;
                                ca7 ca7Var = td2Var.S5;
                                int i51 = z8 ? ca7Var.P3() ? jwb.fa : jwb.ea : ca7Var.P3() ? jwb.ha : jwb.ga;
                                if (!td2Var.N6.l() || jwb.f1(i51)) {
                                    jwb.S1.setColor(td2Var.c2(i51));
                                } else {
                                    jwb.S1.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.qc : jwb.oe));
                                }
                            }
                            if (this.C && !z6) {
                                float f35 = i28;
                                jwb.M2.setAlpha((int) ((jwb.M2.getAlpha() / 255.0f) * f35));
                                jwb.S1.setAlpha((int) (f35 * (jwb.S1.getAlpha() / 255.0f)));
                            }
                            boolean z9 = sd2Var.i || sd2Var.k || ((poll = td2Var.l5) != null && poll.quiz && sd2Var.l && (td2Var.Y4 || td2Var.Z4 || td2Var.a5 || (this.x && (!this.v || this.w))));
                            int i52 = sd2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(i2f.b((int) Math.ceil(((sd2Var.d - i52) * this.r) + i52), 0, 100)));
                            float ceil2 = (-am.M(6.5f)) - ((int) Math.ceil(jwb.M2.measureText(format)));
                            float M17 = am.M(14.0f);
                            if (!z9 || (staticLayout = sd2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = td2Var.W4;
                                    canvas2.drawText(format, ceil2, M17 + f14, jwb.M2);
                                    int M18 = td2Var.d7 - am.M(76.0f);
                                    float f36 = sd2Var.h;
                                    float f37 = ((sd2Var.g - f36) * this.r) + f36;
                                    if (z6) {
                                        int color3 = jwb.S1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? am.M(37.33f) : 0);
                                        i35 = i25;
                                        jwb.S1.setColor(vo2.o(i35, (alpha3 << 4) / ru7.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - am.M(f6), 0.0f), am.M(6.0f) + i47, M19, am.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, am.M(f6), am.M(f6), jwb.S1);
                                        jwb.S1.setColor(color3);
                                        rectF2.set(0.0f, am.M(6.0f) + i47, f38, am.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, am.M(f6), am.M(f6), jwb.S1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z9) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - am.M(15.5f);
                                        float centerY = rectF2.centerY() + td2Var.W4;
                                        float M21 = am.M(7.0f);
                                        float M22 = am.M(z4 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = td2Var.l5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || sd2Var.l) ? jwb.K4[td2Var.S5.P3() ? 1 : 0] : jwb.L4[td2Var.S5.P3() ? 1 : 0];
                                        rg0.t(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (td2Var.Dd == null) {
                                            Paint paint3 = new Paint(1);
                                            td2Var.Dd = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        td2Var.Dd.setColor(jwb.S1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, td2Var.Dd);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, jwb.M2);
                            int M182 = td2Var.d7 - am.M(76.0f);
                            float f362 = sd2Var.h;
                            float f372 = ((sd2Var.g - f362) * this.r) + f362;
                            if (z6) {
                            }
                            if (z9) {
                            }
                        }
                        if (!D4 || (!(td2Var.Y4 || td2Var.Z4 || td2Var.a5 || (this.x && (!this.v || this.w))) || z6 || this.C)) {
                            if (td2Var.B2()) {
                                jwb.a2.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.rc : jwb.pe));
                            } else {
                                jwb.a2.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.sc : jwb.qe));
                            }
                            if (this.C && !z6) {
                                jwb.a2.setAlpha((int) ((255 - i28) * (jwb.a2.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-am.M(f6), am.M(f8) + i47, f25 - am.M(z5 ? 71.0f : 58.0f), am.M(f8) + i47, jwb.a2);
                            if (D4) {
                                if (td2Var.b5) {
                                    i31 = i24;
                                    if (i31 != td2Var.f5 || z6) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (td2Var.S5.P3()) {
                                                jwb.X1.setColor(td2Var.c2(td2Var.B2() ? jwb.Lb : jwb.Kb));
                                            } else {
                                                jwb.X1.setColor(td2Var.c2(td2Var.B2() ? jwb.sd : jwb.rd));
                                            }
                                            if (this.C && !z6) {
                                                jwb.X1.setAlpha((int) ((255 - i28) * (jwb.X1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -am.M(z5 ? 35.0f : 22.0f);
                                            float M23 = am.M(9.0f);
                                            float M24 = am.M(z4 ? 8.0f : 8.5f);
                                            if (z4) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, am.M(4.0f), am.M(4.0f), jwb.X1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, jwb.X1);
                                                if (!z6) {
                                                }
                                            }
                                            int M25 = am.M(z4 ? 8.0f : 8.5f);
                                            i32 = jwb.k7;
                                            if (td2Var.S5.P3() && td2Var.c2(i32) == -1) {
                                                i32 = jwb.rb;
                                            }
                                            td2Var.h7[i24].h(-1, td2Var.S5.P3() ? jwb.qc : jwb.oe, i32);
                                            i33 = M25 / 2;
                                            td2Var.h7[i24].e((-am.M(z5 ? 35.0f : 22.0f)) - i33, am.M(9.0f) - i33, M25, M25);
                                            td2Var.h7[i24].i(z4 ? am.M(5.0f) : 0.0f);
                                            td2Var.h7[i24].l(z4 ? 19.0f : 20.0f);
                                            td2Var.h7[i24].a(canvas3);
                                            if (sd2Var.t != null && sd2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = td2Var.h7[i24].getProgress();
                                                float U1 = am.U1(0.5f, 1.0f, progress3);
                                                sd2Var.z.i0(am.M(8.0f) + ((-am.M(!z5 ? 35.0f : 22.0f)) - i33), am.M(9.0f) - (am.M(20.0f) / 2), am.M(20.0f), am.M(20.0f));
                                                ImageReceiver imageReceiver = sd2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), sd2Var.z.x(), ru7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = sd2Var.z;
                                                canvas4.scale(U1, U1, imageReceiver2.L0, imageReceiver2.s());
                                                sd2Var.z.setAlpha(progress3);
                                                sd2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-am.M(z5 ? 35.0f : 22.0f), am.M(9.0f), am.M(11.0f), this.J);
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
                                        jwb.X1.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.qc : jwb.oe));
                                        if (this.C && !z6) {
                                            jwb.X1.setAlpha((int) ((255 - i28) * (jwb.X1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-am.M(z5 ? 35.0f : 22.0f)) - am.M(8.5f), am.M(9.0f) - am.M(8.5f), am.M(8.5f) + (-am.M(23.0f)), am.M(8.5f) + am.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, td2Var.g5, false, jwb.X1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z5) {
                                if (sd2Var.i) {
                                    if (this.L == null) {
                                        Path path = new Path();
                                        this.L = path;
                                        path.moveTo(-am.M(3.66f), am.M(0.16f));
                                        this.L.lineTo(am.M(-1.0f), am.M(3.0f));
                                        this.L.lineTo(am.M(3.66f), am.M(-3.0f));
                                    }
                                    if (this.K == null) {
                                        Paint paint5 = new Paint(1);
                                        this.K = paint5;
                                        paint5.setStyle(Paint.Style.STROKE);
                                        this.K.setStrokeCap(Paint.Cap.ROUND);
                                        this.K.setStrokeJoin(Paint.Join.ROUND);
                                    }
                                    this.K.setStrokeWidth(am.M(1.833f));
                                    this.K.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.qc : jwb.oe));
                                    canvas4.save();
                                    canvas4.translate(-am.M(z5 ? 35.0f : 22.0f), am.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    jwb.a2.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.qc : jwb.oe));
                                    canvas4.drawCircle(-am.M(z5 ? 35.0f : 22.0f), am.M(9.0f), am.M(2.5f), jwb.a2);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (td2Var.S5.P3()) {
                            }
                            if (this.C) {
                                jwb.X1.setAlpha((int) ((255 - i28) * (jwb.X1.getAlpha() / 255.0f)));
                            }
                            float f432 = -am.M(z5 ? 35.0f : 22.0f);
                            float M232 = am.M(9.0f);
                            float M242 = am.M(z4 ? 8.0f : 8.5f);
                            if (z4) {
                            }
                            int M252 = am.M(z4 ? 8.0f : 8.5f);
                            i32 = jwb.k7;
                            if (td2Var.S5.P3()) {
                                i32 = jwb.rb;
                            }
                            td2Var.h7[i24].h(-1, td2Var.S5.P3() ? jwb.qc : jwb.oe, i32);
                            i33 = M252 / 2;
                            td2Var.h7[i24].e((-am.M(z5 ? 35.0f : 22.0f)) - i33, am.M(9.0f) - i33, M252, M252);
                            td2Var.h7[i24].i(z4 ? am.M(5.0f) : 0.0f);
                            td2Var.h7[i24].l(z4 ? 19.0f : 20.0f);
                            td2Var.h7[i24].a(canvas3);
                            if (sd2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = td2Var.h7[i24].getProgress();
                                float U12 = am.U1(0.5f, 1.0f, progress32);
                                sd2Var.z.i0(am.M(8.0f) + ((-am.M(!z5 ? 35.0f : 22.0f)) - i33), am.M(9.0f) - (am.M(20.0f) / 2), am.M(20.0f), am.M(20.0f));
                                ImageReceiver imageReceiver3 = sd2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), sd2Var.z.x(), ru7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = sd2Var.z;
                                canvas4.scale(U12, U12, imageReceiver22.L0, imageReceiver22.s());
                                sd2Var.z.setAlpha(progress32);
                                sd2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-am.M(z5 ? 35.0f : 22.0f), am.M(9.0f), am.M(11.0f), this.J);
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
                jwb.P2.setAlpha(i50);
                if (D4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (D4) {
                }
                if (td2Var.B2()) {
                }
                if (this.C) {
                    jwb.a2.setAlpha((int) ((255 - i28) * (jwb.a2.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-am.M(f6), am.M(f8) + i47, f25 - am.M(z5 ? 71.0f : 58.0f), am.M(f8) + i47, jwb.a2);
                if (D4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (td2Var.S5.P3()) {
                }
                if (this.C) {
                }
                float f4322 = -am.M(z5 ? 35.0f : 22.0f);
                float M2322 = am.M(9.0f);
                float M2422 = am.M(z4 ? 8.0f : 8.5f);
                if (z4) {
                }
                int M2522 = am.M(z4 ? 8.0f : 8.5f);
                i32 = jwb.k7;
                if (td2Var.S5.P3()) {
                }
                td2Var.h7[i24].h(-1, td2Var.S5.P3() ? jwb.qc : jwb.oe, i32);
                i33 = M2522 / 2;
                td2Var.h7[i24].e((-am.M(z5 ? 35.0f : 22.0f)) - i33, am.M(9.0f) - i33, M2522, M2522);
                td2Var.h7[i24].i(z4 ? am.M(5.0f) : 0.0f);
                td2Var.h7[i24].l(z4 ? 19.0f : 20.0f);
                td2Var.h7[i24].a(canvas3);
                if (sd2Var.t != null) {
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
            sd2 sd2Var2 = (sd2) j10.g(1, arrayList5);
            int i57 = sd2Var2.b;
            int i58 = sd2Var2.c;
            if (sd2Var2.A != null) {
                i57 = am.X1(ae2Var.L1, sd2Var2.C, i57);
                i58 = am.X1(ae2Var.L1, sd2Var2.D, i58);
            }
            i14 = td2Var.jb + i57 + i58;
        }
        if (this.s) {
            i15 = ae2Var.V2 ? am.X1(ae2Var.L1, ae2Var.X2, td2Var.P1) : td2Var.P1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i56;
            i17 = i55;
        } else {
            int M26 = am.M(f8) + i14;
            int M27 = am.M(44.33f);
            no8 no8Var = this.l;
            TLRPC.Poll poll6 = td2Var.l5;
            no8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? jwb.I2 : jwb.F2).getColor());
            i16 = i56;
            i17 = i55;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (td2Var.hb != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                td2Var.hb.k1(td2Var);
                canvas4.restore();
            }
            if ((!td2Var.Y4 && !td2Var.Z4 && !td2Var.a5) || z6 || this.C) {
                int color4 = jwb.a2.getColor();
                if (td2Var.B2()) {
                    jwb.a2.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.sc : jwb.qe));
                } else {
                    jwb.a2.setColor(td2Var.c2(td2Var.S5.P3() ? jwb.rc : jwb.pe));
                }
                if (this.C && !z6) {
                    jwb.a2.setAlpha((int) ((255 - i53) * (jwb.a2.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + am.M(35.0f)) - am.M(f6), f45, ((f44 + am.M(35.0f)) + f25) - am.M(58.0f), f45, jwb.a2);
                jwb.a2.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        rp8 rp8Var2 = this.k;
        float b = rp8Var2 != null ? rp8Var2.b() : 0.0f;
        float f46 = (D4 || (hoVar = td2Var.B3) == null || !hoVar.isVisible()) ? 0.0f : 1.0f;
        boolean z10 = td2Var.t2;
        float f47 = z10 ? 1.0f : 0.0f;
        if (z10) {
            int M28 = am.M((td2Var.S5.P3() || td2Var.E6 || td2Var.J) ? f6 : 8.0f) + td2Var.getCurrentBackgroundLeft();
            int M29 = am.M(f8) + i14;
            if (td2Var.S5.P3()) {
                jwb.M2.setColor(td2Var.c2(jwb.Ob));
            } else {
                jwb.M2.setColor(td2Var.c2(jwb.Bd));
            }
            f10 = b;
            td2Var.L2.set(M28, M29, td2Var.C2 + M28, am.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i54) {
                drawable3.setBounds(M28 - am.M(this.b ? 6.0f : 0.0f), M29, td2Var.C2 + M28, am.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (td2Var.S5.T3() && (rp8Var = this.k) != null) {
                rp8Var.c(td2Var.c2(td2Var.S5.P3() ? jwb.Ob : jwb.Bd));
                this.k.setBounds(i16, M29, i17, am.M(44.0f) + M29);
                this.k.d((-am.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (td2Var.q2 != null) {
                canvas4.save();
                canvas4.translate(M28 + td2Var.A2, am.M(14.5f) + M29);
                td2Var.q2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (td2Var.A3 != null) {
                float M30 = ((1.0f - f46) * am.M(6.0f)) + am.M(25.0f) + i14;
                canvas4.save();
                if (ae2Var.x0) {
                    canvas4.translate(((td2Var.getBackgroundDrawableRight() + ae2Var.i0) + (td2Var.getBackgroundDrawableLeft() + ae2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((td2Var.getBackgroundDrawableRight() + td2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                td2Var.A3.setBounds(-1, -1, 1, 1);
                ho hoVar2 = td2Var.A3;
                TLRPC.Poll poll7 = td2Var.l5;
                hoVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? jwb.I2 : jwb.F2).getColor());
                td2Var.A3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (D4 || td2Var.B3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (am.M(3.0f) * f47) + ah4.A(1.0f, f46, am.M(6.0f), am.M(41.0f) + i14);
            canvas4.save();
            if (ae2Var.x0) {
                canvas4.translate(((td2Var.getBackgroundDrawableRight() + ae2Var.i0) + (td2Var.getBackgroundDrawableLeft() + ae2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            td2Var.B3.setBounds(-1, -1, 1, 1);
            ho hoVar3 = td2Var.B3;
            TLRPC.Poll poll8 = td2Var.l5;
            hoVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? jwb.I2 : jwb.F2).getColor());
            f11 = 1.0f;
            kt3.b(canvas4, td2Var.B3, 1.0f - f10);
            canvas4.restore();
        }
        j(j6);
        canvas4.restore();
        if (f10 >= f11) {
            td2Var.b0(true);
        }
        k99 k99Var = td2Var.q3;
        if (k99Var != null) {
            if ((k99Var.e || k99Var.f) && (b97Var = td2Var.N6) != null) {
                canvas4.save();
                canvas4.clipPath(b97Var.n());
                Paint paint6 = td2Var.q3.i;
                ca7 ca7Var2 = td2Var.S5;
                int c24 = td2Var.c2((ca7Var2 == null || !ca7Var2.P3() || td2Var.S5.t1) ? jwb.Ld : jwb.Rb);
                jwb.j1();
                paint6.setColor(jwb.r1(0.2f, c24));
                td2Var.q3.c(canvas4, td2Var.n0, td2Var.t0, b97Var.getBounds(), td2Var.T1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.S4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((sd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        no8 no8Var = this.l;
        if (no8Var != null) {
            no8Var.a.setState(StateSet.NOTHING);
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
    public final void i(ca7 ca7Var, boolean z) {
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
        tc9 tc9Var;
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
        sd2 sd2Var;
        Boolean bool;
        pg0 Y;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i8;
        tc9 tc9Var2;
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
        sd2 sd2Var2;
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
        edc edcVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        ho hoVar;
        int currentTime;
        int i17;
        TLRPC.Message message2;
        edc edcVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i18;
        boolean z17;
        int i19;
        ca7 ca7Var2 = ca7Var;
        td2 td2Var = this.a;
        tc9 tc9Var3 = td2Var.N;
        ArrayList arrayList5 = td2Var.S4;
        int i20 = td2Var.c6;
        if (td2Var.o5 == null) {
            td2Var.o5 = new c1c();
        }
        td2Var.a5 = false;
        td2Var.C0(0);
        td2Var.x9 = true;
        td2Var.H9 = !td2Var.w6;
        td2Var.N1 = false;
        int min = Math.min(am.M(500.0f), ca7Var2.m1());
        td2Var.d7 = am.M(31.0f) + min;
        TLRPC.MessageMedia o1 = ca7.o1(ca7Var2.k);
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
            td2Var.Z4 = z21;
            z2 = z18;
            td2Var.a5 = ca7Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = jh6.L0(2131750649);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? jh6.L0(z23 ? 2131746103 : 2131754233) : z23 ? jh6.L0(2131746246) : jh6.L0(2131754234);
            }
            L0 = L02;
            td2Var.l5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            td2Var.m5 = pollResults2.results;
            td2Var.n5 = pollResults2.total_voters;
            CharSequence charSequence6 = ca7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                ca7Var2.l0();
                this.d = ca7Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = td2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = td2Var.d7 - am.M(38.0f);
                this.e = M2 - am.M(18.0f);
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
                        this.n = new dp8(i20, td2Var, td2Var.fc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                    }
                    z17 = z19;
                    i19 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(ca7Var2, tL_messageMediaPoll.results.solution_media, ca7Var, i19, zo8.c(-3, ca7Var2.k), !z);
                    dp8 dp8Var = this.n;
                    if (dp8Var.T) {
                        this.f = dp8Var.i(i19);
                    }
                    if (td2Var.N0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(jh6.L0(2131746104), jwb.Y2, min - am.M(30.0f), TextUtils.TruncateAt.END), jwb.Y2, min - am.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                aa7 aa7Var = new aa7(ca7Var2, this.d, jwb.a3, i19 - am.M(11.0f));
                td2Var.s3 = aa7Var;
                int M3 = am.M(37.0f) + aa7Var.b();
                int i22 = this.f;
                this.g = M3 + (i22 > 0 ? i22 + am.M(14.0f) : 0);
                z3 = false;
                td2Var.Ta = an.update(0, (View) td2Var, false, td2Var.Ta, (ArrayList<z97>) td2Var.s3.f);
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
            td2Var.Z4 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) o1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = jh6.L0((!todoList.others_can_complete || ca7Var2.A0() == djc.h(i20).e()) ? 2131748195 : 2131748315);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (ca7Var2.L2 && (message2 = ca7Var2.k) != null && (edcVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = edcVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        td2Var.Y4 = ca7Var2.V4();
        this.w = ca7Var2.F2();
        float f4 = f;
        this.x = h2e.a(eq8.a(ca7Var2), 7);
        if (td2Var.Y4) {
            ca7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = ay3.l(new SpannableStringBuilder(tL_textWithEntities.text), jwb.O2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable D5 = ca7.D5(l, arrayList6, jwb.O2.getFontMetricsInt(), true);
            ca7.a(D5, tL_textWithEntities.entities, td2Var.S5.P3(), false, false);
            charSequence = D5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, jwb.O2, (am.M(2.0f) + min) - (td2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        td2Var.n2 = staticLayout;
        td2Var.Sa = an.update(0, (View) td2Var, false, td2Var.Sa, staticLayout);
        StaticLayout staticLayout2 = td2Var.n2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i23 = 0; i23 < lineCount; i23++) {
                f2 = 0.0f;
                if (td2Var.n2.getLineLeft(i23) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, jwb.T2, min, truncateAt), jwb.T2, (am.M(2.0f) + min) - (td2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        td2Var.g3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = jh6.a0;
            if (!z8) {
                i17 = 0;
                if (z25) {
                    td2Var.i3 = -((int) Math.ceil(td2Var.g3.getLineLeft(0)));
                }
                td2Var.i3 = i17;
            } else if (z25) {
                i17 = 0;
                td2Var.i3 = i17;
            } else {
                td2Var.i3 = (int) Math.ceil(r7 - td2Var.g3.getLineWidth(0));
            }
        }
        int M4 = min - am.M(ca7Var2.P3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (td2Var.l6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? jwb.I2 : jwb.F2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) o1;
                ellipsize = (td2Var.S5.P3() || td2Var.S5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? jh6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(ca7.z0(tL_messageMediaToDo2))) : jh6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(ca7.z0(tL_messageMediaToDo2)), fi3.k(djc.t0, td2Var.S5.a1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? jh6.L0(2131747791) : jh6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? jh6.L0(2131747792) : jh6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!td2Var.Z4 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) o1;
                int i24 = tL_messageMediaPoll2.poll.close_date;
                if (i24 > 0 && (currentTime = i24 - ConnectionsManager.getInstance(i20).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    f03 f03Var = this.j;
                    if (f03Var == null) {
                        f03Var = new f03(new c61((byte) 3, this, z26));
                        this.j = f03Var;
                    }
                    z9 = z5;
                    f03Var.a(currentTime);
                    ho hoVar2 = td2Var.B3;
                    if (hoVar2 == null) {
                        ho hoVar3 = new ho(false, true, true);
                        td2Var.B3 = hoVar3;
                        hoVar3.setCallback(td2Var);
                        hoVar2 = td2Var.B3;
                        hoVar2.b = 17;
                        hoVar2.N = am.q.x;
                    }
                    hoVar2.w(am.M(11.0f));
                    td2Var.B3.u(((z9 || z6) ? jwb.I2 : jwb.F2).getColor());
                    td2Var.B3.t(jh6.M(currentTime, z26), !z, true);
                    hoVar = td2Var.A3;
                    if (hoVar == null) {
                        ho hoVar4 = new ho(false, true, true);
                        td2Var.A3 = hoVar4;
                        hoVar4.setCallback(td2Var);
                        hoVar = td2Var.A3;
                        hoVar.b = 17;
                        hoVar.N = am.q.x;
                    }
                    hoVar.w(am.M(13.0f));
                    td2Var.A3.u(((!z9 || z6) ? jwb.I2 : jwb.F2).getColor());
                    td2Var.A3.t(ellipsize, !z, true);
                    td2Var.z3 = null;
                }
            }
            z9 = z5;
            f03 f03Var2 = this.j;
            if (f03Var2 != null) {
                f03Var2.b();
            }
            td2Var.B3 = null;
            hoVar = td2Var.A3;
            if (hoVar == null) {
            }
            hoVar.w(am.M(13.0f));
            td2Var.A3.u(((!z9 || z6) ? jwb.I2 : jwb.F2).getColor());
            td2Var.A3.t(ellipsize, !z, true);
            td2Var.z3 = null;
        }
        td2Var.b3(ca7Var2);
        e(z24 ? 30 : li7.s1(i20).n4.T.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) o1).results) == null) {
            td0 td0Var = this.I;
            if (td0Var != null) {
                td0Var.d(null, false);
            }
        } else {
            td0 td0Var2 = this.I;
            if (td0Var2 != null) {
                td0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && td2Var.b5 && td2Var.c5) {
            try {
                td2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = td2Var.N0 && (td2Var.b5 || td2Var.d5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = td2Var.R4;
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
                sd2 sd2Var3 = (sd2) obj5;
                sd2Var3.b();
                td2 td2Var2 = sd2Var3.E;
                an.release(td2Var2, sd2Var3.r);
                sd2Var3.r = null;
                an.release(td2Var2, sd2Var3.B);
                sd2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = td2Var.N0 && (td2Var.Y4 || td2Var.Z4 || td2Var.a5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i26 = 0; i26 < size2; i26++) {
                    sd2 sd2Var4 = (sd2) arrayList2.get(i26);
                    int i27 = sd2Var4.f;
                    sd2Var4.d = (int) Math.ceil(((sd2Var4.d - i27) * this.r) + i27);
                    float f7 = sd2Var4.h;
                    sd2Var4.g = ((sd2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            td2Var.b5 = false;
            td2Var.f5 = -1;
            ifa B = ifa.B(i20);
            ca7 ca7Var3 = td2Var.S5;
            bArr = ca7Var3 == null ? null : (byte[]) B.w.get("poll_" + ca7Var3.E1());
        }
        int i28 = ca7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = td2Var.n2;
        int height = i28 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i29 = 100;
        if (z2) {
            td2Var.v1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) o1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    dp8 dp8Var2 = new dp8(i20, td2Var, td2Var.fc, false);
                    this.m = dp8Var2;
                    dp8Var2.b.s0(td2Var.S0);
                }
                int M5 = ((td2Var.d7 - am.M(13.0f)) - am.M(2.0f)) - am.M(2.0f);
                tc9Var = tc9Var3;
                i2 = min;
                arrayList3 = arrayList2;
                obj3 = an.class;
                obj4 = xx3.class;
                this.m.o(ca7Var2, tL_messageMediaPoll3.attached_media, ca7Var, M5, zo8.c(-2, ca7Var2.k), !z);
                dp8 dp8Var3 = this.m;
                if (dp8Var3.T) {
                    this.o = M5;
                    int i30 = dp8Var3.i(M5);
                    this.p = i30;
                    int M6 = am.M(4.0f) + am.M(4.0f) + i30;
                    this.q = M6;
                    height += M6;
                }
                if (td2Var.N0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                tc9Var = tc9Var3;
                i2 = min;
                obj3 = an.class;
                obj4 = xx3.class;
            }
            j1c.b(tL_messageMediaPoll3.poll, djc.h(i20).e());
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
                ca7 ca7Var4 = td2Var.S5;
                int i36 = i32;
                if (!ca7Var4.L2 || (message = ca7Var4.k) == null || (edcVar = message.translatedPoll) == null) {
                    i9 = i33;
                } else {
                    ArrayList arrayList11 = edcVar.b;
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
                CharSequence n = ay3.n(new SpannableStringBuilder(pollAnswer.text.text), jwb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i39);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable E5 = ca7.E5(n, arrayList13, jwb.P2.getFontMetricsInt(), true, 1.2f, i39);
                    z12 = z11;
                    bArr2 = bArr3;
                    i10 = 0;
                    ca7.a(E5, pollAnswer.text.entities, td2Var.S5.P3(), false, false);
                    charSequence4 = E5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                    bArr2 = bArr3;
                    i10 = 0;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    i11 = ((an[]) spannable.getSpans(i10, charSequence5.length(), obj3)).length + ((xx3[]) spannable.getSpans(i10, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    i11 = 0;
                }
                i34 = i39 + i11;
                if (arrayList != null) {
                    for (int i40 = 0; i40 < arrayList.size(); i40++) {
                        TLRPC.PollAnswer pollAnswer4 = ((sd2) arrayList.get(i40)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((sd2) arrayList.get(i40)).s.option, pollAnswer.option))) {
                            sd2Var2 = (sd2) arrayList.get(i40);
                            break;
                        }
                    }
                }
                sd2Var2 = null;
                sd2 sd2Var5 = new sd2(td2Var);
                if (sd2Var2 != null) {
                    sd2Var5.v = sd2Var2.v;
                    sd2Var5.w = sd2Var2.w;
                    sd2Var5.x = sd2Var2.x;
                    sd2Var2.x = null;
                } else {
                    int c2 = td2Var.c2(jwb.i6);
                    sd2Var5.v = c2;
                    sd2Var5.w = jwb.Y(c2, 0, 0);
                }
                if (sd2Var5.x == null) {
                    sd2Var5.x = new bp8(i20, td2Var);
                }
                String c = zo8.c(pollAnswer.unshuffled_index, ca7Var2.k);
                bp8 bp8Var = sd2Var5.x;
                bp8Var.f = this.u;
                sd2 sd2Var6 = sd2Var2;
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
                ca7Var2 = ca7Var;
                bp8Var.g(ca7Var2, pollAnswer.media, ca7Var, c, !z);
                if (td2Var.N0) {
                    sd2Var5.a();
                }
                sd2Var5.w.setCallback(td2Var);
                sd2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, jwb.P2, i2 - am.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                sd2Var5.p = staticLayout5;
                sd2Var5.o = false;
                sd2Var5.r = an.update(0, (View) td2Var, false, sd2Var5.r, staticLayout5);
                sd2Var5.b = am.M(52.0f) + i42;
                sd2Var5.c = sd2Var5.p.getHeight();
                sd2Var5.u = z29;
                if (sd2Var6 != null && sd2Var6.u != z29) {
                    StaticLayout staticLayout6 = sd2Var6.p;
                    sd2Var5.A = staticLayout6;
                    sd2Var5.B = an.update(0, (View) td2Var, false, sd2Var5.B, staticLayout6);
                    sd2Var5.C = sd2Var6.b;
                    sd2Var5.D = sd2Var6.c;
                }
                arrayList5.add(sd2Var5);
                arrayList8.add(sd2Var5);
                int w = gp9.w(26.66f, sd2Var5.c, i42);
                int lineCount2 = sd2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? sd2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && sd2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - am.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i44 = 0;
                    while (i44 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i44);
                        int i45 = w;
                        int i46 = size6;
                        if (Arrays.equals(sd2Var5.s.option, pollAnswerVoters.option)) {
                            bp8 bp8Var2 = sd2Var5.x;
                            if (bp8Var2 != null) {
                                boolean z31 = !td2Var.l6 && (td2Var.Y4 || td2Var.a5 || td2Var.Z4 || (this.x && (!this.v || this.w)));
                                bp8Var2.E.a(z31, (sd2Var6 == null || z) ? false : true);
                                bp8 bp8Var3 = sd2Var5.x;
                                int i47 = pollAnswerVoters.voters;
                                if (sd2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                bp8Var3.j(i47, z16);
                                sd2Var5.x.i(pollAnswerVoters.recent_voters, (sd2Var6 == null || z) ? false : true);
                                float e = sd2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) am.M(10.0f)) > e;
                                sd2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i14 = i45;
                                } else {
                                    sd2Var5.c = am.M(22.0f) + sd2Var5.c;
                                    i14 = am.M(22.0f) + i45;
                                }
                                z14 = true;
                            } else {
                                i14 = i45;
                                z14 = false;
                            }
                            sd2Var5.i = pollAnswerVoters.chosen;
                            int i48 = pollAnswerVoters.voters;
                            sd2Var5.j = i48;
                            sd2Var5.l = pollAnswerVoters.correct;
                            if ((td2Var.Y4 || td2Var.Z4 || td2Var.a5 || (this.x && (!this.v || this.w))) && (i15 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = i2f.a(i48 / i15, f3, f4) * 100.0f;
                                i16 = (int) a;
                                sd2Var5.d = i16;
                                sd2Var5.e = a - i16;
                            } else {
                                f3 = f5;
                                sd2Var5.d = 0;
                                sd2Var5.e = f3;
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
                                sd2Var5.x.E.a(false, (sd2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i49 = 0;
                                while (i49 < size7) {
                                    arrayList4 = arrayList3;
                                    sd2 sd2Var7 = (sd2) arrayList4.get(i49);
                                    if (Arrays.equals(sd2Var5.s.option, sd2Var7.s.option)) {
                                        sd2Var5.f = sd2Var7.d;
                                        sd2Var5.h = sd2Var7.g;
                                        sd2Var5.k = sd2Var7.i;
                                        break;
                                    }
                                    i49++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = sd2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i13 = i36;
                                        td2Var.f5 = i13;
                                        td2Var.b5 = true;
                                        td2Var.c5 = true;
                                        bArr3 = null;
                                    } else {
                                        i13 = i36;
                                    }
                                    if (td2Var.Y4 || this.w || !this.v) {
                                        contains = td2Var.S5.x1.contains(sd2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = td2Var.h7;
                                        if (contains) {
                                            checkBoxBaseArr[i13].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i13].g(false, false);
                                        }
                                    } else {
                                        td2Var.h7[i13].g(sd2Var5.i, false);
                                    }
                                    td2Var.h7[i13].e = 0.85f;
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
                            if (td2Var.Y4) {
                            }
                            contains = td2Var.S5.x1.contains(sd2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = td2Var.h7;
                            if (contains) {
                            }
                            td2Var.h7[i13].e = 0.85f;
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
                if (td2Var.Y4) {
                }
                contains = td2Var.S5.x1.contains(sd2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = td2Var.h7;
                if (contains) {
                }
                td2Var.h7[i13].e = 0.85f;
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
            nd2 nd2Var = td2Var.hb;
            if (nd2Var == null || !nd2Var.Y() || !tL_messageMediaPoll3.poll.open_answers || td2Var.Z4 || ca7Var2.r1 || ca7Var2.k3() || tL_messageMediaPoll3.poll.answers.size() >= li7.s1(i50).n4.T.f()) {
                height = i51;
            } else {
                if (this.l == null) {
                    no8 no8Var = new no8(td2Var.getContext(), td2Var.fc);
                    this.l = no8Var;
                    no8Var.setCallback(td2Var);
                    no8Var.a.setCallback(td2Var);
                }
                this.s = true;
                nd2 nd2Var2 = td2Var.hb;
                int P = nd2Var2 != null ? nd2Var2.P(td2Var) : 0;
                boolean z33 = P > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(am.M(44.33f), P);
                td2Var.P1 = max;
                height = i51 + max;
            }
            int size8 = arrayList16.size();
            int i52 = 0;
            while (i52 < size8) {
                Object obj9 = arrayList16.get(i52);
                i52++;
                sd2 sd2Var8 = (sd2) obj9;
                sd2Var8.b();
                sd2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i29;
        } else {
            Object obj10 = an.class;
            Object obj11 = xx3.class;
            tc9Var = tc9Var3;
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
                    CharSequence n2 = ay3.n(new SpannableStringBuilder(todoItem.title.text), jwb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i56);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable E52 = ca7.E5(n2, arrayList18, jwb.P2.getFontMetricsInt(), true, 1.2f, i56);
                        i4 = 0;
                        ca7.a(E52, todoItem.title.entities, td2Var.S5.P3(), false, false);
                        charSequence2 = E52;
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
                        i7 = ((an[]) spannable2.getSpans(i4, charSequence2.length(), obj)).length + ((xx3[]) spannable2.getSpans(i4, charSequence2.length(), obj2)).length;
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
                            sd2Var = (sd2) arrayList17.get(i57);
                            TLRPC.TodoItem todoItem2 = sd2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    sd2Var = null;
                    Boolean E = ifa.B(i20).E(ca7Var2, todoItem);
                    sd2 sd2Var9 = new sd2(td2Var);
                    sd2Var9.q = sd2Var != null ? sd2Var.q : null;
                    if (sd2Var != null) {
                        sd2Var9.v = sd2Var.v;
                        Y = sd2Var.w;
                        sd2Var9.w = Y;
                        bool = E;
                    } else {
                        int c22 = td2Var.c2(jwb.i6);
                        sd2Var9.v = c22;
                        bool = E;
                        Y = jwb.Y(c22, 0, 0);
                        sd2Var9.w = Y;
                    }
                    Y.setCallback(td2Var);
                    if (sd2Var != null) {
                        sd2Var9.y = sd2Var.y;
                        sd2Var9.z = sd2Var.z;
                        sd2Var.y = null;
                        sd2Var.z = null;
                    }
                    if (sd2Var9.y == null) {
                        sd2Var9.y = new zc0();
                    }
                    if (sd2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(td2Var);
                        sd2Var9.z = imageReceiver;
                        imageReceiver.q0(am.M(20.0f));
                    }
                    if (td2Var.N0) {
                        sd2Var9.a();
                    }
                    sd2Var9.i = false;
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
                                sd2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject b2 = li7.s1(i20).b2(fi3.n(todoCompletion2.completed_by));
                                sd2Var9.y.k(b2);
                                sd2Var9.z.U(b2, sd2Var9.y, null);
                                sd2Var9.q = new ysb(fi3.l(b2), 12.0f);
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
                        sd2Var9.i = bool.booleanValue();
                    }
                    if (!sd2Var9.i || ca7Var2.q()) {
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
                    sd2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, jwb.P2, i2 - am.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    sd2Var9.p = staticLayout7;
                    sd2Var9.r = an.update(0, (View) td2Var, false, sd2Var9.r, staticLayout7);
                    sd2Var9.b = am.M(52.0f) + i53;
                    sd2Var9.c = sd2Var9.p.getHeight();
                    sd2Var9.u = false;
                    if (sd2Var != null && sd2Var.u) {
                        StaticLayout staticLayout8 = sd2Var.p;
                        sd2Var9.A = staticLayout8;
                        sd2Var9.B = an.update(0, (View) td2Var, false, sd2Var9.B, staticLayout8);
                        sd2Var9.C = sd2Var.b;
                        sd2Var9.D = sd2Var.c;
                    }
                    arrayList5.add(sd2Var9);
                    arrayList8.add(sd2Var9);
                    i53 = gp9.w(26.66f, sd2Var9.c, i53);
                    td2Var.h7[i6].g(sd2Var9.i, !z);
                    td2Var.h7[i6].e = 1.0f;
                    i54 = i6 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i5;
                }
                int size11 = arrayList17.size();
                int i61 = 0;
                while (i61 < size11) {
                    Object obj12 = arrayList17.get(i61);
                    i61++;
                    sd2 sd2Var10 = (sd2) obj12;
                    ImageReceiver imageReceiver2 = sd2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.K();
                        sd2Var10.z = null;
                    }
                }
                height = i53;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = td2Var.d7 - am.M(76.0f);
        int size12 = arrayList5.size();
        for (int i62 = 0; i62 < size12; i62++) {
            ((sd2) arrayList5.get(i62)).g = Math.max(am.M(5.0f) / M8, r6.d / 100.0f);
        }
        td2Var.setMessageObjectInternal(ca7Var2);
        this.b = false;
        if (!td2Var.l6 || td2Var.t2) {
            this.b = true;
            M = am.M(13.0f) + height;
        } else {
            M = height - am.M(10.0f);
        }
        int M9 = am.M(73.0f);
        int i63 = td2Var.jb;
        td2Var.u0 = M9 + i63 + M;
        if (td2Var.I) {
            td2Var.jb = i63 - am.M(1.0f);
        }
        td2Var.D2 = false;
        if (z9 || z6) {
            int i64 = 0;
            int i65 = 0;
            i8 = 3;
            while (i64 < 3) {
                i65 = Math.max(i65, (int) Math.ceil(jwb.M2.measureText(i64 == 0 ? jh6.L0(2131746768) : i64 == 1 ? jh6.L0(2131746814) : jh6.L0(2131747792))));
                i64++;
            }
            int extraTimeX = td2Var.getExtraTimeX() + td2Var.P9 + (ca7Var2.P3() ? am.M(20.0f) : 0);
            tc9Var.getClass();
            tc9Var2 = tc9Var;
            if (tc9Var2.p && !td2Var.z2() && extraTimeX >= ((td2Var.d7 - am.M(76.0f)) - i65) / 2) {
                td2Var.u0 = am.M(18.0f) + td2Var.u0;
                td2Var.D2 = true;
            }
        } else {
            tc9Var2 = tc9Var;
            i8 = 3;
        }
        tc9Var2.getClass();
        if (tc9Var2.p) {
            return;
        }
        tc9Var2.o(i2, i8);
        td2Var.u0 = gp9.w(12.0f, tc9Var2.m, td2Var.u0);
        int extraTimeX2 = td2Var.getExtraTimeX() + td2Var.P9 + (ca7Var2.P3() ? am.M(20.0f) : 0);
        if (td2Var.z2() || extraTimeX2 < (td2Var.d7 - am.M(24.0f)) - tc9Var2.r) {
            return;
        }
        td2Var.u0 = am.M(16.0f) + td2Var.u0;
        tc9Var2.k -= am.M(16.0f);
    }

    public final void j(long j) {
        td0 td0Var;
        ca7 ca7Var;
        td2 td2Var = this.a;
        ArrayList arrayList = td2Var.S4;
        if (td2Var.b5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = td2Var.j5 + j;
            td2Var.j5 = f;
            if (f >= 500.0f) {
                td2Var.j5 = 500.0f;
                f = 500.0f;
            }
            if (td2Var.i5) {
                td2Var.g5 = (am.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                td2Var.g5 = 4.0f - ((1.0f - am.F.getInterpolation(f / 500.0f)) * (td2Var.h5 ? 360 : ru7.s4));
            }
            if (td2Var.j5 == 500.0f) {
                boolean z = td2Var.i5;
                if (z) {
                    this.E += 270.0f;
                    td2Var.g5 = -266.0f;
                }
                td2Var.i5 = !z;
                if (td2Var.h5) {
                    td2Var.h5 = false;
                }
                td2Var.j5 = 0.0f;
            }
            td2Var.invalidate();
        }
        if (!td2Var.t5 || ((ca7Var = td2Var.S5) != null && ca7Var.L0)) {
            float f2 = td2Var.u5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                td2Var.u5 = f3;
                if (f3 < 0.0f) {
                    td2Var.u5 = 0.0f;
                }
                td2Var.invalidate();
            }
        } else {
            float f4 = td2Var.u5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                td2Var.u5 = f5;
                if (f5 > 1.0f) {
                    td2Var.u5 = 1.0f;
                }
                td2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = td2Var.T4 + j;
            td2Var.T4 = f6;
            if (f6 >= 300.0f) {
                td2Var.T4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = am.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                td2Var.b5 = false;
                if (td2Var.d5 && td2Var.e5 && (td0Var = this.I) != null) {
                    td0Var.d(null, false);
                }
                td2Var.d5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((sd2) arrayList.get(i)).k = false;
                }
            }
            td2Var.invalidate();
        }
    }
}
