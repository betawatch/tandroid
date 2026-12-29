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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ke0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final pd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public yz2 j;
    public es8 k;
    public ar8 l;
    public qr8 m;
    public qr8 n;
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

    public vd2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new ua((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            nd2 nd2Var = (nd2) arrayList.get(i2);
            int i3 = nd2Var.d;
            if (i3 > 0) {
                nd2Var.d = i3 + 1;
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
        nn nnVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        al9 al9Var;
        pd2 pd2Var = this.a;
        ld6 ld6Var = pd2Var.A4;
        wd2 wd2Var = pd2Var.Vb;
        if ((this.d instanceof Spannable) && pd2Var.w3 != null && pd2Var.z4 == -1 && !pd2Var.Rc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (pd2Var.B4 == 1 || pd2Var.y4 != null))) {
                int x = (int) motionEvent.getX();
                int V1 = (int) pd2Var.V1(motionEvent);
                float f2 = x;
                float f3 = pd2Var.A5;
                if (f2 >= f3) {
                    float f4 = V1;
                    float f5 = pd2Var.B5;
                    if (f4 >= f5) {
                        ac7 ac7Var = pd2Var.w3;
                        if (f2 <= f3 + ac7Var.c && f4 <= f5 + ac7Var.c(wd2Var)) {
                            int i = (int) (f4 - pd2Var.B5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < pd2Var.w3.f.size() && ((zb7) pd2Var.w3.f.get(i3)).s(pd2Var.w3.f, wd2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                zb7 zb7Var = (zb7) pd2Var.w3.f.get(i2);
                                float f6 = pd2Var.A5;
                                if (zb7Var.o()) {
                                    try {
                                        f = pd2Var.w3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        ug4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int s = (int) (i - zb7Var.s(pd2Var.w3.f, wd2Var));
                                int lineForVertical = zb7Var.e.getLineForVertical(s);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = zb7Var.n + zb7Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = zb7Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + zb7Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, y6f.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nn.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof w6f) || w6f.h) && !nm.E1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof nn) {
                                                nn nnVar2 = pd2Var.w4;
                                                if (nnVar2 == null || nnVar2 != characterStyle2) {
                                                    pd2Var.x3(1);
                                                    pd2Var.w4 = (nn) characterStyleArr3[0];
                                                    pd2Var.B4 = 1;
                                                }
                                            } else {
                                                pd6 pd6Var = pd2Var.x4;
                                                if (pd6Var == null || pd6Var.i != characterStyle2) {
                                                    ld6Var.l(pd6Var, true);
                                                    float[] fArr = pd2.Se;
                                                    pd6 pd6Var2 = new pd6(characterStyleArr3[0], pd2Var.Dc, f7, s, 0);
                                                    pd2Var.x4 = pd6Var2;
                                                    pd6Var2.d(yle.u0(pd2Var.W5.c4() ? yle.xc : yle.we, pd2Var.Dc));
                                                    if (zb7Var.M && (al9Var = pd2Var.v8) != null) {
                                                        pd2Var.x4.d(yle.q1(yle.I.o() ? 0.13f : 0.1f, al9Var.h()));
                                                    }
                                                    pd2Var.C0 = i2;
                                                    pd2Var.B0 = -1;
                                                    pd2Var.B4 = 1;
                                                    try {
                                                        ed6 b = pd2Var.x4.b();
                                                        int[] f22 = pd2.f2(spannable, pd2Var.x4.i);
                                                        int i6 = f22[0];
                                                        int i7 = zb7Var.n;
                                                        int i8 = i6 - i7;
                                                        f22[0] = i8;
                                                        f22[1] = f22[1] - i7;
                                                        b.d(zb7Var.e, i8, 0.0f);
                                                        zb7Var.e.getSelectionPath(f22[0], f22[1], b);
                                                        if (f22[1] >= zb7Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < pd2Var.w3.f.size()) {
                                                                zb7 zb7Var2 = (zb7) pd2Var.w3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = zb7Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, y6f.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        ug4.g(e, z4);
                                                                        ld6Var.a(pd2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                        pd2Var.Qc = z4;
                                                                        pd2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = zb7Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                pd6 pd6Var3 = pd2Var.x4;
                                                                if (characterStyle3 != pd6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                ed6 b2 = pd6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(zb7Var2.e, i5, zb7Var2.s(pd2Var.w3.f, wd2Var) - zb7Var.s(pd2Var.w3.f, wd2Var));
                                                                    int i12 = (f22[z3 ? 1 : 0] + zb7Var.n) - zb7Var2.n;
                                                                    zb7Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < zb7Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    ug4.g(e, z4);
                                                                    ld6Var.a(pd2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                    pd2Var.Qc = z4;
                                                                    pd2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (f22[i5] <= zb7Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                zb7 zb7Var3 = (zb7) pd2Var.w3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = zb7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, y6f.class);
                                                                } else {
                                                                    int i16 = zb7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                pd6 pd6Var4 = pd2Var.x4;
                                                                if (characterStyle4 != pd6Var4.i) {
                                                                    break;
                                                                }
                                                                ed6 b3 = pd6Var4.b();
                                                                i13 -= zb7Var3.w;
                                                                int i17 = f22[0];
                                                                int i18 = zb7Var.n;
                                                                int i19 = zb7Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (f22[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(zb7Var3.e, i20, i13);
                                                                zb7Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > zb7Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    ld6Var.a(pd2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                    pd2Var.Qc = z4;
                                                    pd2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            pd2Var.Qc = z4;
                                            pd2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof nn) && (nnVar = pd2Var.w4) == characterStyle5) {
                                            if (pd2Var.Eb.K1(nnVar)) {
                                                z = true;
                                                try {
                                                    pd2Var.x3(1);
                                                    pd2Var.w4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    ug4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            pd2Var.x3(1);
                                            pd2Var.w4 = null;
                                        } else {
                                            pd6 pd6Var5 = pd2Var.x4;
                                            if (pd6Var5 != null && characterStyle5 == (characterStyle = pd6Var5.i)) {
                                                pd2Var.Eb.K(pd2Var, characterStyle, false);
                                                pd2Var.x3(1);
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
                pd2Var.x3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                pd2Var.y4 = null;
                pd2Var.u3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        pd2 pd2Var = this.a;
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var != null) {
            TLRPC.MessageMedia r1 = dc7.r1(dc7Var);
            if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
                byte b = 0;
                if (pd2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), pd2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = pd2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                jmc jmcVar = tL_messageMediaPoll.results;
                boolean z3 = pd2Var.c5;
                boolean z4 = (z3 || pd2Var.d5 || !this.w || jmcVar == null || jmcVar.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || pd2Var.d5 || this.x) ? false : true;
                gmc gmcVar = tL_messageMediaPoll.poll;
                boolean z6 = gmcVar.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = fj6.M0(2131746708, null);
                    b = 84;
                } else if (!z4 || (gmcVar.multiple_choice && z5 && z2)) {
                    if (gmcVar.multiple_choice && z5) {
                        charSequence = fj6.M0(2131746687, null);
                        b = 83;
                    } else if (!pd2Var.p6 && z6 && ((z3 && (!this.v || this.w)) || (pd2Var.d5 && jmcVar.total_voters != 0))) {
                        charSequence = fj6.a0(null, null, 2131746636, Integer.valueOf(jmcVar.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = fj6.a0(null, null, 2131746636, Integer.valueOf(jmcVar.total_voters));
                    b = 80;
                } else if (dc7Var.M0) {
                    charSequence = nm.K2(fj6.M0(2131746642, null), false, -nm.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = nm.I2(fj6.G(jmcVar.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        es8 es8Var = new es8(pd2Var, pd2Var.Dc);
                        this.k = es8Var;
                        es8Var.setCallback(pd2Var);
                        es8Var.a.setCallback(pd2Var);
                        es8Var.d.setCallback(pd2Var);
                    }
                    pd2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    pd2Var.x2 = true;
                    pd2Var.B2 = b;
                    pd2Var.z0();
                }
                pd2Var.a0(z);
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
        pd2 pd2Var;
        boolean z;
        id2 id2Var;
        int i;
        ar8 ar8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        pd2 pd2Var2 = this.a;
        ld6 ld6Var = pd2Var2.A4;
        int[] iArr2 = pd2Var2.Q2;
        int[] iArr3 = pd2Var2.O2;
        Drawable[] drawableArr = pd2Var2.M2;
        ArrayList arrayList = pd2Var2.W4;
        dc7 dc7Var = pd2Var2.W5;
        int i6 = 0;
        if (dc7Var.T == 0 && (((!pd2Var2.f5 && !pd2Var2.h5) || dc7Var.Q4()) && !arrayList.isEmpty())) {
            dc7 dc7Var2 = pd2Var2.W5;
            if (dc7Var2.D == 17 && dc7Var2.D4()) {
                int x = (int) motionEvent.getX();
                int V1 = (int) pd2Var2.V1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((pd2Var2.o5 == -1 && !pd2Var2.w5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, V1);
                        return false;
                    }
                    if (pd2Var2.z5 != -1) {
                        pd2Var2.playSoundEffect(0);
                        if (pd2Var2.W5 != null && (id2Var = pd2Var2.Eb) != null && pd2Var2.z5 == 0) {
                            id2Var.l2(pd2Var2);
                        }
                        pd2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    if (pd2Var2.E5) {
                        pd2Var2.playSoundEffect(0);
                        pd2Var2.H0();
                        pd2Var2.E5 = false;
                        h();
                        return false;
                    }
                    if (pd2Var2.w5) {
                        pd2Var2.playSoundEffect(0);
                        pd2Var2.H0();
                        pd2Var2.w5 = false;
                        pd2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    pd6 pd6Var = pd2Var2.x4;
                    if (pd6Var != null) {
                        CharacterStyle characterStyle = pd6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            pd2Var2.Eb.K(pd2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(pd2Var2);
                        }
                        pd2Var2.x3(4);
                        return false;
                    }
                    if (pd2Var2.o5 == -1) {
                        return false;
                    }
                    pd2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        nd2 nd2Var = (nd2) arrayList.get(pd2Var2.o5);
                        ImageReceiver imageReceiver = nd2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = nd2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = nd2Var.s.unshuffled_index;
                        id2 id2Var2 = pd2Var2.Eb;
                        if (id2Var2 != null) {
                            id2Var2.r(pd2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (pd2Var2.W5.r1) {
                        Toast.makeText(pd2Var2.getContext(), fj6.M0(pd2Var2.W5.Q4() ? 2131748099 : 2131748097, null), 1).show();
                    } else {
                        nd2 nd2Var2 = (nd2) arrayList.get(pd2Var2.o5);
                        TLRPC.PollAnswer pollAnswer2 = nd2Var2.s;
                        if (pd2Var2.c5 || pd2Var2.d5) {
                            new ArrayList().add(pollAnswer2);
                            pd2Var2.Eb.v0(pd2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                pd2Var = pd2Var2;
                                pd2Var2.Eb.g1(pd2Var, arrayList2, nd2Var2.j, nm.M(50.0f) + nd2Var2.a, pd2Var2.Gb + nd2Var2.b);
                            } else {
                                gmc gmcVar = pd2Var2.p5;
                                if (gmcVar == null || !gmcVar.multiple_choice) {
                                    int i8 = pd2Var2.o5;
                                    pd2Var2.j5 = i8;
                                    pd2Var2.f5 = true;
                                    pd2Var2.n5 = 0.0f;
                                    pd2Var2.l5 = true;
                                    pd2Var2.k5 = 360.0f;
                                    pd2Var2.m5 = false;
                                    if (nd2Var2.t != null) {
                                        pd2Var2.k4(i8, true);
                                    } else {
                                        pd2Var2.g5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        pd2Var = pd2Var2;
                                        pd2Var2.Eb.g1(pd2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = pd2Var2.W5.x1.contains(pollAnswer2);
                                    dc7 dc7Var3 = pd2Var2.W5;
                                    if (contains) {
                                        dc7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        pd2Var2.n7[pd2Var2.o5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        dc7Var3.x1.add(pollAnswer2);
                                        pd2Var2.n7[pd2Var2.o5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            pd2Var2 = pd2Var;
                        }
                    }
                    pd2Var2.o5 = -1;
                    pd2Var2.invalidate();
                    return false;
                }
                pd2Var2.o5 = -1;
                pd2Var2.w5 = false;
                pd2Var2.z5 = -1;
                pd2Var2.E5 = false;
                pd2Var2.x3(4);
                int i9 = pd2Var2.C5;
                if (i9 != -1 && pd2Var2.D5 != -1 && Math.abs(x - i9) < nm.M(20.0f) && Math.abs(V1 - pd2Var2.D5) < nm.M(20.0f)) {
                    pd2Var2.E5 = true;
                    h();
                    pd2Var2.invalidate();
                    return true;
                }
                if (pd2Var2.x5 && (i4 = pd2Var2.u5) != -1 && x >= i4 && x <= nm.M(40.0f) + i4 && V1 >= (i5 = pd2Var2.v5) && V1 <= nm.M(40.0f) + i5) {
                    pd2Var2.w5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(pd2Var2.u5 - nm.M(8.0f), pd2Var2.v5 - nm.M(8.0f), nm.M(32.0f) + pd2Var2.u5, nm.M(32.0f) + pd2Var2.v5);
                        drawableArr[0].setHotspot(x, V1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    pd2Var2.invalidate();
                    return true;
                }
                if (pd2Var2.W5.M0) {
                    h();
                    pd2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    nd2 nd2Var3 = (nd2) arrayList.get(i10);
                    int M = (nd2Var3.b + pd2Var2.Gb) - nm.M(13.0f);
                    StaticLayout staticLayout = nd2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = nd2Var3.m;
                        if (f >= f2) {
                            float f3 = V1;
                            float f4 = nd2Var3.n;
                            if (f3 >= f4 && !pd2Var2.W5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = V1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= nd2Var3.p.getHeight()) {
                                    int lineForVertical = nd2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = nd2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = nd2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + nd2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) nd2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof w6f) || w6f.h) && !nm.E1())) {
                                            pd6 pd6Var2 = pd2Var2.x4;
                                            if (pd6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    ug4.g(e, z2);
                                                    i3 = nd2Var3.a;
                                                    if (x >= i3) {
                                                        if (V1 > nm.M(26.0f) + M + nd2Var3.c) {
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
                                                    ug4.g(e, z2);
                                                    i3 = nd2Var3.a;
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
                                            ld6Var.l(pd6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            ule uleVar = pd2Var2.Dc;
                                            float[] fArr = pd2.Se;
                                            pd6 pd6Var3 = new pd6(clickableSpan, uleVar, f, f3, 0);
                                            pd2Var2.x4 = pd6Var3;
                                            pd6Var3.d(yle.u0(pd2Var2.W5.c4() ? yle.xc : yle.we, pd2Var2.Dc));
                                            pd2Var2.B0 = i10;
                                            pd2Var2.B4 = 4;
                                            pd2Var2.t();
                                            try {
                                                ed6 b = pd2Var2.x4.b();
                                                int[] f22 = pd2.f2(spannable, pd2Var2.x4.i);
                                                b.d(nd2Var3.p, f22[i], 0.0f);
                                                nd2Var3.p.getSelectionPath(f22[i], f22[1], b);
                                            } catch (Exception e4) {
                                                ug4.g(e4, true);
                                            }
                                            ld6Var.a(pd2Var2.x4, 4);
                                            try {
                                                pd2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                ug4.g(e, z2);
                                                i3 = nd2Var3.a;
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
                    i3 = nd2Var3.a;
                    if (x >= i3 && x <= (i3 + pd2Var2.j7) - nm.M(31.0f) && V1 >= M) {
                        if (V1 > nm.M(26.0f) + M + nd2Var3.c) {
                            pd2Var2.o5 = i10;
                            or8 or8Var = nd2Var3.x;
                            boolean z5 = (or8Var == null || !or8Var.h || x <= (nd2Var3.a + pd2Var2.j7) - nm.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                nd2Var3.w.setHotspot(x, V1);
                                nd2Var3.w.setState(iArr2);
                                pd2Var2.invalidate();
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
                if (!z4 && this.s && (ar8Var = this.l) != null) {
                    qw9 qw9Var = ar8Var.a;
                    if (ar8Var.getBounds().contains(x, V1)) {
                        qw9Var.setHotspot(x, V1);
                        qw9Var.setState(ar8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    pd2Var2.z5 = i2;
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
        qr8 qr8Var;
        qr8 qr8Var2;
        pd2 pd2Var = this.a;
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var != null && dc7Var.D == 17 && !dc7Var.B4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int V1 = (int) pd2Var.V1(motionEvent);
            qr8 qr8Var3 = this.m;
            if (qr8Var3 != null) {
                if (qr8Var3.b0 && qr8Var3.a.f && qr8Var3.O.e(x - qr8Var3.P, V1 - qr8Var3.Q, action)) {
                    if (action == 0) {
                        pd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    pd2Var.j1 = true;
                    pd2Var.invalidate();
                    return true;
                }
                qr8 qr8Var4 = this.m;
                if ((qr8Var4.b0 || qr8Var4.a0) && qr8Var4.k(x, V1, action)) {
                    pd2Var.j1 = true;
                    pd2Var.invalidate();
                    return true;
                }
            }
            if (pd2Var.W5.L0 && (qr8Var2 = this.n) != null) {
                if (qr8Var2.b0 && qr8Var2.a.f && qr8Var2.O.e(x - qr8Var2.P, V1 - qr8Var2.Q, action)) {
                    if (action == 0) {
                        pd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    pd2Var.j1 = true;
                    pd2Var.invalidate();
                    return true;
                }
                qr8 qr8Var5 = this.n;
                if ((qr8Var5.b0 || qr8Var5.a0) && qr8Var5.k(x, V1, action)) {
                    pd2Var.j1 = true;
                    pd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                qr8 qr8Var6 = this.m;
                if (qr8Var6 != null && qr8Var6.W && qr8Var6.getBounds().contains(x, V1)) {
                    this.G = (byte) -2;
                    pd2Var.invalidate();
                    return true;
                }
                if (pd2Var.W5.L0 && (qr8Var = this.n) != null && qr8Var.W && qr8Var.getBounds().contains(x, V1)) {
                    this.G = (byte) -3;
                    pd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                pd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    qr8 qr8Var7 = this.m;
                    ImageReceiver imageReceiver = qr8Var7.b;
                    TLRPC.MessageMedia messageMedia = qr8Var7.X;
                    id2 id2Var = pd2Var.Eb;
                    if (id2Var != null) {
                        id2Var.r(pd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    qr8 qr8Var8 = this.n;
                    ImageReceiver imageReceiver2 = qr8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = qr8Var8.X;
                    id2 id2Var2 = pd2Var.Eb;
                    if (id2Var2 != null) {
                        id2Var2.r(pd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                pd2Var.invalidate();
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
        pd2 pd2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = pd2Var.n7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = pd2Var.n7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new ke0(pd2Var.g6, pd2Var, nm.M(16.0f), nm.M(7.0f), nm.O(1.0f));
                return;
            }
            return;
        }
        pd2Var.n7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = pd2Var.n7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, pd2Var.Dc, pd2Var);
            pd2Var.n7[i3].k(false);
            pd2Var.n7[i3].j(true);
            pd2Var.n7[i3].d(9);
            i3++;
        }
        if (this.I != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x06ff, code lost:
    
        if (r64.y != r3) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x10cb, code lost:
    
        if (r42 == false) goto L647;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0cf9  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0d82  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0e56  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0eab  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0ec6  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x102d  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x103d  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x106a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x1081  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x1093  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x109f  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x10cf  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x10df  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x10f4  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x1104  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x111f  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x112f  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x1142  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x114a  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x1170  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x11d0  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x1173  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x1132  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x1125  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x1107  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x10f8  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x10bf  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x1096  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x1084  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x1052  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0fa3  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0e6d  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0e23  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0d7a  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x1205 A[EDGE_INSN: B:589:0x1205->B:590:0x1205 BREAK  A[LOOP:0: B:232:0x0924->B:246:0x11ef], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:592:0x1218  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x1244  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x1346  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x134b  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x1365  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x136b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x1539  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x1541  */
    /* JADX WARN: Removed duplicated region for block: B:714:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:724:0x1449  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x1368  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x1350  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x1257  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x123f  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x03b4  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas) {
        int h2;
        int h22;
        int h23;
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        int M;
        int compactAvatarColumnWidth;
        int M2;
        float f4;
        boolean z;
        float f5;
        int i3;
        int i4;
        long j;
        int i5;
        pd2 pd2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f6;
        wd2 wd2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        qr8 qr8Var;
        int i8;
        int i9;
        float f7;
        float f8;
        ?? r12;
        float f9;
        int i10;
        int i11;
        int i12;
        float f10;
        int i13;
        long j2;
        boolean Q4;
        float f11;
        int i14;
        int max;
        int i15;
        ArrayList arrayList2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z2;
        float f12;
        float f13;
        tb9 tb9Var;
        db7 db7Var;
        es8 es8Var;
        uo uoVar;
        byte[] bArr;
        TLRPC.PollAnswer pollAnswer;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        float f14;
        int i28;
        int i29;
        int i30;
        float f15;
        long j3;
        ArrayList arrayList3;
        int i31;
        int i32;
        Canvas canvas2;
        int i33;
        RectF rectF2;
        int i34;
        int i35;
        Canvas canvas3;
        int i36;
        int i37;
        int i38;
        float f16;
        int i39;
        StaticLayout staticLayout;
        gmc gmcVar;
        CheckBoxBase checkBoxBase;
        or8 or8Var;
        CheckBoxBase checkBoxBase2;
        byte[] bArr2;
        int i40;
        gmc gmcVar2;
        float f17;
        float M3;
        int extraTextX;
        float f18;
        float f19;
        Canvas canvas4 = canvas;
        pd2 pd2Var2 = this.a;
        ArrayList arrayList4 = pd2Var2.W4;
        int[] iArr2 = pd2Var2.O2;
        Drawable[] drawableArr2 = pd2Var2.M2;
        RectF rectF3 = pd2Var2.i4;
        wd2 wd2Var2 = pd2Var2.Vb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (pd2Var2.W5.c4()) {
            h2 = pd2Var2.h2(yle.Qc);
            h22 = pd2Var2.h2(pd2Var2.M2() ? yle.Yb : yle.dc);
            h23 = pd2Var2.h2(yle.Sc);
        } else {
            h2 = pd2Var2.h2(yle.Pc);
            h22 = pd2Var2.h2(pd2Var2.M2() ? yle.Zd : yle.Yd);
            h23 = pd2Var2.h2(yle.Rc);
        }
        yle.I2.setColor(h2);
        TextPaint textPaint = yle.J2;
        textPaint.linkColor = h23;
        textPaint.setColor(h2);
        yle.G2.setColor(h2);
        yle.N2.setColor(h22);
        yle.z2.setColor(h22);
        yle.C2.setColor(h22);
        canvas4.save();
        int i41 = pd2Var2.W5.L0 ? this.g : 0;
        if (wd2Var2.k3) {
            float f20 = i41;
            f = nm.V1(wd2Var2.j3 ? this.g : 0.0f, f20, wd2Var2.N1);
            float f21 = f - f20;
            canvas4.translate(0.0f, f21);
            f2 = f21;
        } else {
            f = i41;
            f2 = 0.0f;
        }
        float f22 = f2;
        if (wd2Var2.I2) {
            int i42 = pd2Var2.Gb;
            i = h2;
            i2 = h22;
            f3 = 0.0f;
            canvas4.translate(0.0f, nm.Y1(wd2Var2.N1, wd2Var2.J2, i42) + (-i42));
        } else {
            i = h2;
            i2 = h22;
            if (wd2Var2.w2) {
                float f23 = pd2Var2.Gb;
                float f24 = wd2Var2.N1;
                float z3 = sh4.z(1.0f, f24, wd2Var2.x2, f23 * f24);
                if (pd2Var2.W5.D5()) {
                    z3 -= pd2Var2.Gb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, z3);
            } else {
                f3 = 0.0f;
            }
        }
        if (wd2Var2.x0) {
            canvas4.translate(f3, wd2Var2.k0);
        }
        if (!pd2Var2.W5.c4()) {
            if (pd2Var2.g7) {
                M2 = nm.M(91.0f);
            } else if (pd2Var2.q3()) {
                M2 = nm.M(68.0f);
            } else {
                M = nm.M(20.0f);
                compactAvatarColumnWidth = pd2Var2.getCompactAvatarColumnWidth();
            }
            f4 = M2;
            z = wd2Var2.x0;
            if (z) {
                f4 += wd2Var2.h0;
            }
            f5 = f4;
            float f25 = pd2Var2.j7;
            if (z) {
                f25 += wd2Var2.i0 - wd2Var2.h0;
            }
            float f26 = f25;
            int M4 = (int) (f5 - nm.M(9.0f));
            float f27 = f5 + f26;
            int M5 = (int) (f27 - nm.M(22.0f));
            if (f <= nm.M(8.0f)) {
                if (pd2Var2.v8 == null) {
                    pd2Var2.v8 = new al9(pd2Var2);
                }
                RectF rectF4 = nm.P;
                rectF4.set(0.0f, nm.M(5.0f), f26 - nm.M(33.0f), f - nm.M(3.0f));
                rectF4.offset(f5 + nm.M(1.0f), ((((nm.M(10.0f) + pd2Var2.Gb) + this.q) + pd2Var2.A3) + i41) - f);
                pd2Var2.v8.a(pd2Var2.W5, pd2Var2.Va, pd2Var2.Wa, pd2Var2.Dc, 3);
                int i43 = h23;
                i5 = i41;
                int i44 = i2;
                iArr = iArr2;
                drawableArr = drawableArr2;
                i4 = M5;
                j = j4;
                int i45 = i;
                pd2Var2.v8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
                canvas4 = canvas;
                pd2Var2.v8.f(canvas4, rectF4, 1.0f);
                if (pd2Var2.w3 != null) {
                    int color = yle.U2.getColor();
                    yle.U2.setColor(i45);
                    canvas4.save();
                    canvas4.clipRect(rectF4);
                    qr8 qr8Var2 = this.n;
                    if (qr8Var2 != null && qr8Var2.W) {
                        int M6 = nm.M(10.0f) + ((int) rectF4.left);
                        int M7 = (((int) (rectF4.top + (this.g - nm.M(8.0f)))) - this.f) - nm.M(8.0f);
                        this.n.setBounds(M6, M7, this.e + M6, this.f + M7);
                        this.n.b(pd2Var2.W5.b4());
                        qr8 qr8Var3 = this.n;
                        pd2Var2.h2(pd2Var2.W5.b4() ? yle.yc : yle.Te);
                        mie mieVar = qr8Var3.r;
                        if (mieVar != null) {
                            mieVar.m(i45);
                        }
                        mie mieVar2 = qr8Var3.s;
                        if (mieVar2 != null) {
                            mieVar2.m(i44);
                        }
                        this.n.draw(canvas4);
                    }
                    if (this.c != null) {
                        int color2 = yle.S2.getColor();
                        yle.S2.setColor(pd2Var2.v8.h());
                        canvas4.save();
                        canvas4.translate(rectF4.left + nm.M(10.0f), rectF4.top + nm.M(6.0f));
                        this.c.draw(canvas4);
                        canvas4.restore();
                        yle.S2.setColor(color2);
                        if (this.h != null) {
                            if (this.i != pd2Var2.v8.h()) {
                                this.i = pd2Var2.v8.h();
                                this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                            }
                            pd2Var2.C5 = ((int) rectF4.right) - nm.M(16.33f);
                            pd2Var2.D5 = nm.M(16.33f) + ((int) rectF4.top);
                            canvas4.save();
                            canvas4.scale(0.85f, 0.85f, pd2Var2.C5, pd2Var2.D5);
                            int z4 = oq1.z(2, pd2Var2.C5, this.h);
                            int y = oq1.y(2, pd2Var2.D5, this.h);
                            Drawable drawable = this.h;
                            drawable.setBounds(z4, y, drawable.getIntrinsicWidth() + z4, this.h.getIntrinsicHeight() + y);
                            this.h.draw(canvas4);
                            canvas4.restore();
                        }
                    }
                    yle.V2.setColor(yle.U2.getColor());
                    yle.V2.linkColor = i43;
                    float M8 = rectF4.left + nm.M(10.0f);
                    pd2Var2.A5 = M8;
                    float M9 = rectF4.top + nm.M(25.0f);
                    pd2Var2.B5 = M9;
                    ac7 ac7Var = pd2Var2.w3;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    wd2Var = wd2Var2;
                    i = i45;
                    f6 = 1.0f;
                    arrayList = arrayList4;
                    pd2Var2.h1(M8, M9, canvas, ac7Var.f, ac7Var.e, true, 1.0f, true, false, false, true);
                    float M10 = rectF4.left + nm.M(10.0f);
                    float M11 = rectF4.top + nm.M(25.0f);
                    ac7 ac7Var2 = pd2Var2.w3;
                    pd2Var2.J0(M10, M11, canvas, ac7Var2.f, pd2Var2.qb, true, 1.0f, ac7Var2.e, true);
                    pd2Var = pd2Var2;
                    canvas4 = canvas;
                    canvas4.restore();
                    yle.U2.setColor(color);
                } else {
                    f6 = 1.0f;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    wd2Var = wd2Var2;
                    i = i45;
                    arrayList = arrayList4;
                    pd2Var = pd2Var2;
                }
            } else {
                i3 = M4;
                i4 = M5;
                j = j4;
                i5 = i41;
                pd2Var = pd2Var2;
                drawableArr = drawableArr2;
                rectF = rectF3;
                i6 = i2;
                f6 = 1.0f;
                wd2Var = wd2Var2;
                arrayList = arrayList4;
                iArr = iArr2;
            }
            if (pd2Var.r2 == null) {
                canvas4.save();
                canvas4.translate(f5 + pd2Var.getExtraTextX(), nm.M(15.0f) + pd2Var.Gb + this.q + pd2Var.A3 + i5);
                int alpha = yle.I2.getAlpha();
                if (wd2Var.n3 != null) {
                    yle.I2.setAlpha((int) (wd2Var.N1 * alpha));
                }
                pd2Var.r2.draw(canvas4);
                StaticLayout staticLayout2 = pd2Var.r2;
                nn.drawAnimatedEmojis(canvas4, staticLayout2, pd2Var.pb, 0.0f, null, 0.0f, 0.0f, 0.0f, wd2Var.n3 != null ? wd2Var.N1 : f6, pd2Var.R1(1, staticLayout2.getPaint().getColor()));
                if (wd2Var.n3 != null) {
                    yle.I2.setAlpha(alpha);
                }
                int height = pd2Var.r2.getHeight();
                if (wd2Var.n3 != null) {
                    yle.I2.setAlpha((int) ((f6 - wd2Var.N1) * alpha));
                    wd2Var.n3.draw(canvas4);
                    yle.I2.setAlpha(alpha);
                    StaticLayout staticLayout3 = wd2Var.n3;
                    nn.drawAnimatedEmojis(canvas4, staticLayout3, wd2Var.o3, 0.0f, null, 0.0f, 0.0f, 0.0f, f6 - wd2Var.N1, pd2Var.R1(1, staticLayout3.getPaint().getColor()));
                    i7 = nm.Y1(wd2Var.N1, wd2Var.n3.getHeight(), height);
                } else {
                    i7 = height;
                }
                canvas4.restore();
            } else {
                i7 = 0;
            }
            qr8Var = this.m;
            if (qr8Var == null && qr8Var.W) {
                int M12 = (nm.M(pd2Var.Gb > 0 ? 11.0f : 5.0f) + pd2Var.Gb) - ((int) f22);
                f7 = f5;
                int M13 = nm.M(2.0f) + (((int) f7) - nm.M(9.0f));
                this.m.setBounds(M13, M12, this.o + M13, this.p + M12);
                this.m.b(pd2Var.W5.b4());
                qr8 qr8Var4 = this.m;
                pd2Var.h2(pd2Var.W5.b4() ? yle.yc : yle.Te);
                mie mieVar3 = qr8Var4.r;
                i9 = i;
                if (mieVar3 != null) {
                    mieVar3.m(i9);
                }
                mie mieVar4 = qr8Var4.s;
                i8 = i6;
                if (mieVar4 != null) {
                    mieVar4.m(i8);
                }
                this.m.draw(canvas4);
            } else {
                i8 = i6;
                i9 = i;
                f7 = f5;
            }
            int M14 = nm.M(20.0f) + i7 + pd2Var.Gb + this.q + pd2Var.A3 + i5;
            if (pd2Var.k3 == null) {
                canvas4.save();
                canvas4.translate(pd2Var.m3 + f7 + pd2Var.getExtraTextX(), M14);
                pd2Var.k3.draw(canvas4);
                canvas4.restore();
                TLRPC.MessageMedia s1 = dc7.s1(pd2Var.W5.k);
                if (s1 instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s1;
                    if (!tL_messageMediaPoll.poll.quiz || (!(pd2Var.c5 || pd2Var.d5 || pd2Var.e5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                        f8 = 2.0f;
                        f9 = 0.3f;
                        i10 = 2;
                        pd2Var.u5 = -1;
                    } else {
                        Drawable i210 = pd2Var.i2(pd2Var.W5.c4() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                        if (pd2Var.f5) {
                            i210.setAlpha((int) (this.r * 255.0f));
                        } else {
                            i210.setAlpha(ex7.d4);
                        }
                        pd2Var.u5 = (int) (((f27 - nm.M(23.0f)) - i210.getIntrinsicWidth()) - nm.M(8.0f));
                        pd2Var.v5 = M14 - nm.M(6.0f);
                        int w = oq1.w(2, pd2Var.u5, i210);
                        f9 = 0.3f;
                        int j5 = oq1.j(2, pd2Var.v5, i210);
                        i10 = 2;
                        if (pd2Var.x5) {
                            float f28 = pd2Var.y5;
                            if (f28 < f6) {
                                f8 = 2.0f;
                                f19 = fp.a.getInterpolation(f28);
                                int intrinsicWidth = ((int) (i210.getIntrinsicWidth() * f19)) / 2;
                                int intrinsicHeight = ((int) (i210.getIntrinsicHeight() * f19)) / 2;
                                i210.setBounds(w - intrinsicWidth, j5 - intrinsicHeight, w + intrinsicWidth, j5 + intrinsicHeight);
                                i210.draw(canvas4);
                            }
                        }
                        f8 = 2.0f;
                        f19 = pd2Var.y5;
                        int intrinsicWidth2 = ((int) (i210.getIntrinsicWidth() * f19)) / 2;
                        int intrinsicHeight2 = ((int) (i210.getIntrinsicHeight() * f19)) / 2;
                        i210.setBounds(w - intrinsicWidth2, j5 - intrinsicHeight2, w + intrinsicWidth2, j5 + intrinsicHeight2);
                        i210.draw(canvas4);
                    }
                } else {
                    f8 = 2.0f;
                    f9 = 0.3f;
                    i10 = 2;
                    pd2Var.u5 = -1;
                }
                if (this.I == null || pd2Var.p6) {
                    r12 = 0;
                } else {
                    r12 = 0;
                    int ceil = (int) Math.ceil(pd2Var.k3.getLineLeft(0));
                    int i46 = pd2Var.m3;
                    if (i46 == 0 && ceil == 0) {
                        f18 = ((int) Math.ceil(pd2Var.k3.getLineWidth(0))) + f7 + nm.M(7.0f) + pd2Var.getExtraTextX();
                    } else {
                        if (i46 != 0) {
                            M3 = (i46 + f7) - nm.M(23.0f);
                            extraTextX = pd2Var.getExtraTextX();
                        } else {
                            M3 = (ceil + f7) - nm.M(23.0f);
                            extraTextX = pd2Var.getExtraTextX();
                        }
                        f18 = M3 - extraTextX;
                    }
                    if (pd2Var.i5 && this.C) {
                        ke0 ke0Var = this.I;
                        boolean z5 = pd2Var.h5;
                        float f29 = this.r;
                        if (z5) {
                            f29 = (f6 - f29) / f9;
                        }
                        ke0Var.setAlpha((int) (mvh.a(f29, 0.0f, f6) * 255.0f));
                    } else {
                        this.I.setAlpha(ex7.d4);
                    }
                    this.I.setBounds((int) f18, M14 - nm.M(1.0f), (int) (this.I.c.d.f.a + f18), nm.M(16.0f) + (M14 - nm.M(1.0f)));
                    ke0 ke0Var2 = this.I;
                    Paint paint = pd2Var.T6.c;
                    ke0Var2.c(canvas4);
                }
            } else {
                f8 = 2.0f;
                r12 = 0;
                f9 = 0.3f;
                i10 = 2;
            }
            if (((!pd2Var.d5 || pd2Var.c5 || pd2Var.e5) && !pd2Var.f5) || (gmcVar2 = pd2Var.p5) == null || !gmcVar2.quiz || gmcVar2.close_period == 0 || !pd2Var.p6) {
                i11 = i9;
                i12 = i8;
                f10 = 13.0f;
                i13 = -1;
                j2 = j;
            } else {
                i12 = i8;
                long max2 = Math.max(0L, (pd2Var.p5.close_date * 1000) - ConnectionsManager.getInstance(pd2Var.g6).getCurrentTimeMillis());
                i11 = i9;
                if (this.z != null) {
                    f17 = 1000.0f;
                } else {
                    f17 = 1000.0f;
                }
                this.z = nm.i0((int) Math.ceil(max2 / f17), r12);
                this.A = (int) Math.ceil(yle.N2.measureText(r6));
                this.y = max2;
                if (max2 <= 0 && !pd2Var.d5) {
                    if (pd2Var.W5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                        pd2Var.W5.w0 = 0L;
                    }
                    pd2Var.Eb.d2();
                }
                int M15 = (pd2Var.T6.getBounds().right - this.A) - nm.M(pd2Var.W5.c4() ? 40.0f : 34.0f);
                if (max2 <= 5000) {
                    yle.N2.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.ba : yle.aa));
                }
                if (this.B) {
                    yle.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
                }
                float f30 = f17;
                canvas4.drawText(this.z, M15, nm.M(11.0f) + M14, yle.N2);
                yle.X1.setColor(yle.N2.getColor());
                int v = y69.v(13.0f, this.A, M15);
                int M16 = nm.M(5.1f);
                int M17 = nm.M(6.0f) + M14;
                if (max2 <= 60000) {
                    f10 = 13.0f;
                    RectF rectF5 = rectF;
                    rectF5.set(v - M16, M17 - M16, v + M16, M16 + M17);
                    float min = (max2 / (Math.min(60, pd2Var.p5.close_period) * f30)) * (-360.0f);
                    i13 = -1;
                    canvas4.drawArc(rectF5, -90.0f, min, false, yle.X1);
                    pd2Var.s5.a(min, pd2Var.f5 ? 1.0f - this.r : 1.0f, canvas, yle.X1, rectF5);
                    canvas4 = canvas;
                    rectF = rectF5;
                } else {
                    f10 = 13.0f;
                    i13 = -1;
                    canvas4.drawCircle(v, M17, M16, yle.X1);
                }
                if (max2 > 60000 || this.H != 0.0f) {
                    yle.X1.setAlpha((int) (this.H * 255.0f));
                    float f31 = v;
                    canvas4.drawLine(f31 - (nm.M(2.1f) * this.H), M17 - nm.M(7.5f), (nm.M(2.1f) * this.H) + f31, M17 - nm.M(7.5f), yle.X1);
                    float f32 = M17;
                    canvas4 = canvas;
                    canvas4.drawLine(f31, f32 - (nm.M(3.0f) * this.H), f31, f32, yle.X1);
                    if (max2 <= 60000) {
                        j2 = j;
                        float f33 = this.H - (j2 / 180.0f);
                        this.H = f33;
                        if (f33 < 0.0f) {
                            this.H = 0.0f;
                        }
                        pd2Var.invalidate();
                    }
                }
                j2 = j;
                pd2Var.invalidate();
            }
            if (drawableArr[r12] != null && ((i40 = iArr[r12]) == 1 || i40 == 3)) {
                if (i40 == 3) {
                    canvas4.save();
                    float f34 = pd2Var.y5;
                    canvas4.scale(f34, f34, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
                }
                drawableArr[r12].draw(canvas4);
                if (iArr[r12] == 3) {
                    canvas4.restore();
                }
            }
            Q4 = pd2Var.W5.Q4();
            gmc gmcVar3 = pd2Var.p5;
            boolean z6 = (gmcVar3 == null && gmcVar3.multiple_choice) ? true : r12;
            boolean z7 = (Q4 || !pd2Var.W5.q()) ? r12 : true;
            boolean z8 = (pd2Var.c5 || this.w || !this.v) ? r12 : true;
            if (this.C || z8) {
                f11 = 255.0f;
            } else {
                boolean z9 = pd2Var.h5;
                float f35 = this.r;
                if (z9) {
                    f35 = 1.0f - f35;
                }
                f11 = Math.min(f35 / f9, 1.0f) * 255.0f;
            }
            i14 = (int) f11;
            max = Math.max(pd2Var.Y4, (int) r12);
            while (true) {
                i15 = pd2Var.Z4;
                if (i15 == i13) {
                    i15 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (max <= Math.min(i15, arrayList.size() - 1)) {
                    break;
                }
                ArrayList arrayList5 = arrayList;
                nd2 nd2Var = (nd2) arrayList5.get(max);
                nd2Var.a = (int) f7;
                int i47 = nd2Var.b;
                int i48 = nd2Var.c;
                if (nd2Var.A != null) {
                    i47 = nm.Y1(wd2Var.N1, nd2Var.C, i47);
                    i48 = nm.Y1(wd2Var.N1, nd2Var.D, i48);
                }
                int i49 = i48;
                gvc gvcVar = nd2Var.t;
                if ((gvcVar == null || gvcVar.id != pd2Var.i6) && (((bArr = pd2Var.k6) == null || Arrays.equals(nd2Var.s.option, bArr)) && ((pollAnswer = nd2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, pd2Var.j6)))) {
                    canvas4.save();
                    int i50 = i12;
                    int q1 = yle.q1(0.12f, i50);
                    if (nd2Var.v != q1) {
                        qw9 qw9Var = nd2Var.w;
                        nd2Var.v = q1;
                        i22 = i14;
                        yle.G1(qw9Var, q1, false);
                    } else {
                        i22 = i14;
                    }
                    long j6 = j2;
                    nd2Var.w.setBounds((int) (f7 - nm.M(8.0f)), (pd2Var.Gb + i47) - nm.M(f10), (int) (f27 - nm.M(23.0f)), nm.M(f10) + pd2Var.Gb + i47 + i49);
                    nd2Var.w.draw(canvas4);
                    canvas4.restore();
                    or8 or8Var2 = nd2Var.x;
                    if (or8Var2 != null) {
                        i23 = i3;
                        i25 = i4;
                        or8Var2.setBounds(i23, (pd2Var.Gb + i47) - nm.M(f10), i25, nm.M(f10) + pd2Var.Gb + i47 + i49);
                        i24 = i11;
                        nd2Var.x.k(i24);
                        or8 or8Var3 = nd2Var.x;
                        Paint paint2 = pd2Var.T6.c;
                        or8Var3.c(canvas4);
                    } else {
                        i23 = i3;
                        i24 = i11;
                        i25 = i4;
                    }
                    canvas4.save();
                    nd2Var.m = nm.M(z7 ? 48.0f : 35.0f) + f7;
                    nd2Var.n = pd2Var.Gb + i47;
                    canvas4.translate(nm.M(z7 ? 48.0f : 35.0f) + f7, i47 + pd2Var.Gb);
                    if (wd2Var.x0) {
                        canvas4.translate(0.0f, wd2Var.k0);
                    }
                    int alpha2 = yle.J2.getAlpha();
                    if (nd2Var.A != null) {
                        i26 = alpha2;
                        yle.J2.setAlpha((int) (alpha2 * wd2Var.N1));
                    } else {
                        i26 = alpha2;
                    }
                    canvas4.save();
                    if (Q4 && z7 && nd2Var.q != null && (checkBoxBase2 = pd2Var.n7[max]) != null) {
                        float progress = checkBoxBase2.getProgress();
                        canvas4.translate(0.0f, (-nm.M(7.66f)) * progress);
                        nd2Var.n = ((-nm.M(7.66f)) * progress) + nd2Var.n;
                    }
                    if (max == pd2Var.B0 && pd2Var.A4.h(canvas4, 4)) {
                        pd2Var.invalidate();
                    }
                    if (nd2Var.o && (or8Var = nd2Var.x) != null) {
                        canvas4.translate(-or8Var.d(nm.M(7.0f)), 0.0f);
                    }
                    nd2Var.p.draw(canvas4);
                    StaticLayout staticLayout4 = nd2Var.p;
                    jn jnVar = nd2Var.r;
                    if (nd2Var.A != null) {
                        int i51 = i24;
                        f14 = wd2Var.N1;
                        i27 = i51;
                    } else {
                        i27 = i24;
                        f14 = 1.0f;
                    }
                    i28 = max;
                    i29 = i27;
                    i30 = i25;
                    f15 = f7;
                    int i52 = i26;
                    j3 = j6;
                    arrayList3 = arrayList5;
                    i31 = i23;
                    i32 = i22;
                    nn.drawAnimatedEmojis(canvas, staticLayout4, jnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f14, pd2Var.R1(1, staticLayout4.getPaint().getColor()));
                    if (nd2Var.A != null) {
                        yle.J2.setAlpha((int) ((1.0f - wd2Var.N1) * i52));
                        nd2Var.A.draw(canvas);
                        StaticLayout staticLayout5 = nd2Var.A;
                        nn.drawAnimatedEmojis(canvas, staticLayout5, nd2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - wd2Var.N1, pd2Var.R1(1, staticLayout5.getPaint().getColor()));
                        yle.J2.setAlpha(i52);
                    }
                    canvas.restore();
                    if (Q4 && z7 && nd2Var.q != null && (checkBoxBase = pd2Var.n7[i28]) != null) {
                        float progress2 = checkBoxBase.getProgress();
                        if (progress2 > 0.0f) {
                            mie mieVar5 = nd2Var.q;
                            mieVar5.p = f26 - nm.M(8.0f);
                            mieVar5.c(0.0f, (nd2Var.q.h() / f8) + (nd2Var.p.getHeight() - nm.M(6.0f)), progress2, i50, canvas);
                            i33 = i50;
                            canvas2 = canvas;
                            yle.J2.setAlpha(i52);
                            if (!Q4 || ((!pd2Var.c5 || (!this.w && this.v)) && !pd2Var.d5 && !pd2Var.e5 && ((!this.x || (this.v && !this.w)) && (!this.C || z8)))) {
                                rectF2 = rectF;
                                i34 = 2;
                            } else {
                                gmc gmcVar4 = pd2Var.p5;
                                if (gmcVar4 == null || !gmcVar4.quiz) {
                                    yle.Q1.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.kc : yle.ie));
                                } else {
                                    boolean z10 = nd2Var.l;
                                    dc7 dc7Var = pd2Var.W5;
                                    int i53 = z10 ? dc7Var.c4() ? yle.Z9 : yle.Y9 : dc7Var.c4() ? yle.ba : yle.aa;
                                    if (!pd2Var.T6.l() || yle.e1(i53)) {
                                        yle.Q1.setColor(pd2Var.h2(i53));
                                    } else {
                                        yle.Q1.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.kc : yle.ie));
                                    }
                                }
                                if (this.C && !z8) {
                                    float f36 = i32;
                                    yle.G2.setAlpha((int) ((yle.G2.getAlpha() / 255.0f) * f36));
                                    yle.Q1.setAlpha((int) (f36 * (yle.Q1.getAlpha() / 255.0f)));
                                }
                                boolean z11 = nd2Var.i || nd2Var.k || ((gmcVar = pd2Var.p5) != null && gmcVar.quiz && nd2Var.l && (pd2Var.c5 || pd2Var.d5 || pd2Var.e5 || (this.x && (!this.v || this.w))));
                                int i54 = nd2Var.f;
                                String format = String.format("%d%%", Integer.valueOf(mvh.b((int) Math.ceil(((nd2Var.d - i54) * this.r) + i54), 0, 100)));
                                float ceil2 = (-nm.M(6.5f)) - ((int) Math.ceil(yle.G2.measureText(format)));
                                float M18 = nm.M(14.0f);
                                if (!z11 || (staticLayout = nd2Var.p) == null) {
                                    i38 = 2;
                                } else {
                                    i38 = 2;
                                    if (staticLayout.getLineCount() < 2) {
                                        f16 = pd2Var.a5;
                                        canvas2.drawText(format, ceil2, M18 + f16, yle.G2);
                                        int M19 = pd2Var.j7 - nm.M(76.0f);
                                        float f37 = nd2Var.h;
                                        float f38 = ((nd2Var.g - f37) * this.r) + f37;
                                        if (z8) {
                                            int color3 = yle.Q1.getColor();
                                            int alpha3 = Color.alpha(color3);
                                            float M20 = M19 - (this.u ? nm.M(37.33f) : 0);
                                            i39 = i29;
                                            yle.Q1.setColor(so2.p(i39, (alpha3 << 4) / ex7.d4));
                                            float f39 = f38 * M20;
                                            i34 = i38;
                                            rectF2 = rectF;
                                            rectF2.set(Math.max(f39 - nm.M(f8), 0.0f), nm.M(6.0f) + i49, M20, nm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, nm.M(f8), nm.M(f8), yle.Q1);
                                            yle.Q1.setColor(color3);
                                            rectF2.set(0.0f, nm.M(6.0f) + i49, f39, nm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, nm.M(f8), nm.M(f8), yle.Q1);
                                        } else {
                                            i34 = i38;
                                            rectF2 = rectF;
                                            i39 = i29;
                                        }
                                        if (z11) {
                                            i29 = i39;
                                        } else {
                                            float M21 = rectF2.left - nm.M(15.5f);
                                            float centerY = rectF2.centerY() + pd2Var.a5;
                                            float M22 = nm.M(7.0f);
                                            float M23 = nm.M(z6 ? 4.5f : 7.0f);
                                            float f40 = M21 - M22;
                                            float f41 = centerY - M22;
                                            float f42 = M21 + M22;
                                            float f43 = centerY + M22;
                                            canvas2.saveLayerAlpha(f40, f41, f42, f43, i32);
                                            gmc gmcVar5 = pd2Var.p5;
                                            Drawable drawable2 = (gmcVar5 == null || !gmcVar5.quiz || nd2Var.l) ? yle.E4[pd2Var.W5.c4() ? 1 : 0] : yle.F4[pd2Var.W5.c4() ? 1 : 0];
                                            hh0.s(drawable2, M21 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                            drawable2.draw(canvas2);
                                            if (pd2Var.te == null) {
                                                Paint paint3 = new Paint(1);
                                                pd2Var.te = paint3;
                                                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                            }
                                            pd2Var.te.setColor(yle.Q1.getColor());
                                            i29 = i39;
                                            i32 = i32;
                                            canvas2.drawRoundRect(f40, f41, f42, f43, M23, M23, pd2Var.te);
                                            canvas.restore();
                                        }
                                    }
                                }
                                f16 = 0.0f;
                                canvas2.drawText(format, ceil2, M18 + f16, yle.G2);
                                int M192 = pd2Var.j7 - nm.M(76.0f);
                                float f372 = nd2Var.h;
                                float f382 = ((nd2Var.g - f372) * this.r) + f372;
                                if (z8) {
                                }
                                if (z11) {
                                }
                            }
                            if (!Q4 || (!(pd2Var.c5 || pd2Var.d5 || pd2Var.e5 || (this.x && (!this.v || this.w))) || z8 || this.C)) {
                                if (pd2Var.M2()) {
                                    yle.Y1.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.lc : yle.je));
                                } else {
                                    yle.Y1.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.mc : yle.ke));
                                }
                                if (this.C && !z8) {
                                    yle.Y1.setAlpha((int) ((255 - i32) * (yle.Y1.getAlpha() / 255.0f)));
                                }
                                canvas4 = canvas;
                                canvas4.drawLine(-nm.M(f8), nm.M(f10) + i49, f26 - nm.M(z7 ? 71.0f : 58.0f), nm.M(f10) + i49, yle.Y1);
                                if (Q4) {
                                    if (pd2Var.f5) {
                                        i35 = i28;
                                        if (i35 != pd2Var.j5 || z8) {
                                            rectF = rectF2;
                                            if (this.x || (this.v && !this.w)) {
                                                if (pd2Var.W5.c4()) {
                                                    yle.V1.setColor(pd2Var.h2(pd2Var.M2() ? yle.Fb : yle.Eb));
                                                } else {
                                                    yle.V1.setColor(pd2Var.h2(pd2Var.M2() ? yle.md : yle.ld));
                                                }
                                                if (this.C && !z8) {
                                                    yle.V1.setAlpha((int) ((255 - i32) * (yle.V1.getAlpha() / 255.0f)));
                                                }
                                                float f44 = -nm.M(z7 ? 35.0f : 22.0f);
                                                float M24 = nm.M(9.0f);
                                                float M25 = nm.M(z6 ? 8.0f : 8.5f);
                                                if (z6) {
                                                    i28 = i35;
                                                    canvas.drawRoundRect(f44 - M25, M24 - M25, f44 + M25, M25 + M24, nm.M(4.0f), nm.M(4.0f), yle.V1);
                                                    canvas3 = canvas;
                                                } else {
                                                    i28 = i35;
                                                    canvas3 = canvas;
                                                    canvas3.drawCircle(f44, M24, M25, yle.V1);
                                                    if (!z8) {
                                                    }
                                                }
                                                int M26 = nm.M(z6 ? 8.0f : 8.5f);
                                                i36 = yle.e7;
                                                if (pd2Var.W5.c4() && pd2Var.h2(i36) == -1) {
                                                    i36 = yle.lb;
                                                }
                                                pd2Var.n7[i28].h(-1, pd2Var.W5.c4() ? yle.kc : yle.ie, i36);
                                                i37 = M26 / 2;
                                                pd2Var.n7[i28].e((-nm.M(z7 ? 35.0f : 22.0f)) - i37, nm.M(9.0f) - i37, M26, M26);
                                                pd2Var.n7[i28].i(z6 ? nm.M(5.0f) : 0.0f);
                                                pd2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                                pd2Var.n7[i28].a(canvas3);
                                                if (nd2Var.t != null && nd2Var.z != null) {
                                                    if (this.J == null) {
                                                        Paint paint4 = new Paint(1);
                                                        this.J = paint4;
                                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                    }
                                                    float progress3 = pd2Var.n7[i28].getProgress();
                                                    float V1 = nm.V1(0.5f, 1.0f, progress3);
                                                    nd2Var.z.g0(nm.M(8.0f) + ((-nm.M(!z7 ? 35.0f : 22.0f)) - i37), nm.M(9.0f) - (nm.M(20.0f) / 2), nm.M(20.0f), nm.M(20.0f));
                                                    ImageReceiver imageReceiver = nd2Var.z;
                                                    canvas4 = canvas;
                                                    canvas4.saveLayerAlpha(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), nd2Var.z.w(), ex7.d4, 31);
                                                    canvas4.save();
                                                    ImageReceiver imageReceiver2 = nd2Var.z;
                                                    canvas4.scale(V1, V1, imageReceiver2.O0, imageReceiver2.r());
                                                    nd2Var.z.setAlpha(progress3);
                                                    nd2Var.z.g(canvas4);
                                                    canvas4.restore();
                                                    canvas4.drawCircle(-nm.M(z7 ? 35.0f : 22.0f), nm.M(9.0f), nm.M(11.0f), this.J);
                                                    canvas4.restore();
                                                    canvas4.restore();
                                                }
                                                canvas4 = canvas3;
                                                canvas4.restore();
                                            }
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        } else {
                                            yle.V1.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.kc : yle.ie));
                                            if (this.C && !z8) {
                                                yle.V1.setAlpha((int) ((255 - i32) * (yle.V1.getAlpha() / 255.0f)));
                                            }
                                            rectF2.set((-nm.M(z7 ? 35.0f : 22.0f)) - nm.M(8.5f), nm.M(9.0f) - nm.M(8.5f), nm.M(8.5f) + (-nm.M(23.0f)), nm.M(8.5f) + nm.M(9.0f));
                                            RectF rectF6 = rectF2;
                                            canvas4.drawArc(rectF6, this.E, pd2Var.k5, false, yle.V1);
                                            rectF = rectF6;
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        }
                                    }
                                } else if (!z7) {
                                    if (nd2Var.i) {
                                        if (this.L == null) {
                                            Path path = new Path();
                                            this.L = path;
                                            path.moveTo(-nm.M(3.66f), nm.M(0.16f));
                                            this.L.lineTo(nm.M(-1.0f), nm.M(3.0f));
                                            this.L.lineTo(nm.M(3.66f), nm.M(-3.0f));
                                        }
                                        if (this.K == null) {
                                            Paint paint5 = new Paint(1);
                                            this.K = paint5;
                                            paint5.setStyle(Paint.Style.STROKE);
                                            this.K.setStrokeCap(Paint.Cap.ROUND);
                                            this.K.setStrokeJoin(Paint.Join.ROUND);
                                        }
                                        this.K.setStrokeWidth(nm.M(1.833f));
                                        this.K.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.kc : yle.ie));
                                        canvas4.save();
                                        canvas4.translate(-nm.M(z7 ? 35.0f : 22.0f), nm.M(9.0f));
                                        canvas4.drawPath(this.L, this.K);
                                        canvas4.restore();
                                    } else {
                                        yle.Y1.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.kc : yle.ie));
                                        canvas4.drawCircle(-nm.M(z7 ? 35.0f : 22.0f), nm.M(9.0f), nm.M(2.5f), yle.Y1);
                                    }
                                }
                                rectF = rectF2;
                                i35 = i28;
                                if (this.x) {
                                }
                                if (pd2Var.W5.c4()) {
                                }
                                if (this.C) {
                                    yle.V1.setAlpha((int) ((255 - i32) * (yle.V1.getAlpha() / 255.0f)));
                                }
                                float f442 = -nm.M(z7 ? 35.0f : 22.0f);
                                float M242 = nm.M(9.0f);
                                float M252 = nm.M(z6 ? 8.0f : 8.5f);
                                if (z6) {
                                }
                                int M262 = nm.M(z6 ? 8.0f : 8.5f);
                                i36 = yle.e7;
                                if (pd2Var.W5.c4()) {
                                    i36 = yle.lb;
                                }
                                pd2Var.n7[i28].h(-1, pd2Var.W5.c4() ? yle.kc : yle.ie, i36);
                                i37 = M262 / 2;
                                pd2Var.n7[i28].e((-nm.M(z7 ? 35.0f : 22.0f)) - i37, nm.M(9.0f) - i37, M262, M262);
                                pd2Var.n7[i28].i(z6 ? nm.M(5.0f) : 0.0f);
                                pd2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                pd2Var.n7[i28].a(canvas3);
                                if (nd2Var.t != null) {
                                    if (this.J == null) {
                                    }
                                    float progress32 = pd2Var.n7[i28].getProgress();
                                    float V12 = nm.V1(0.5f, 1.0f, progress32);
                                    nd2Var.z.g0(nm.M(8.0f) + ((-nm.M(!z7 ? 35.0f : 22.0f)) - i37), nm.M(9.0f) - (nm.M(20.0f) / 2), nm.M(20.0f), nm.M(20.0f));
                                    ImageReceiver imageReceiver3 = nd2Var.z;
                                    canvas4 = canvas;
                                    canvas4.saveLayerAlpha(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), nd2Var.z.w(), ex7.d4, 31);
                                    canvas4.save();
                                    ImageReceiver imageReceiver22 = nd2Var.z;
                                    canvas4.scale(V12, V12, imageReceiver22.O0, imageReceiver22.r());
                                    nd2Var.z.setAlpha(progress32);
                                    nd2Var.z.g(canvas4);
                                    canvas4.restore();
                                    canvas4.drawCircle(-nm.M(z7 ? 35.0f : 22.0f), nm.M(9.0f), nm.M(11.0f), this.J);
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
                    i33 = i50;
                    yle.J2.setAlpha(i52);
                    if (Q4) {
                    }
                    rectF2 = rectF;
                    i34 = 2;
                    if (Q4) {
                    }
                    if (pd2Var.M2()) {
                    }
                    if (this.C) {
                        yle.Y1.setAlpha((int) ((255 - i32) * (yle.Y1.getAlpha() / 255.0f)));
                    }
                    canvas4 = canvas;
                    canvas4.drawLine(-nm.M(f8), nm.M(f10) + i49, f26 - nm.M(z7 ? 71.0f : 58.0f), nm.M(f10) + i49, yle.Y1);
                    if (Q4) {
                    }
                    rectF = rectF2;
                    i35 = i28;
                    if (this.x) {
                    }
                    if (pd2Var.W5.c4()) {
                    }
                    if (this.C) {
                    }
                    float f4422 = -nm.M(z7 ? 35.0f : 22.0f);
                    float M2422 = nm.M(9.0f);
                    float M2522 = nm.M(z6 ? 8.0f : 8.5f);
                    if (z6) {
                    }
                    int M2622 = nm.M(z6 ? 8.0f : 8.5f);
                    i36 = yle.e7;
                    if (pd2Var.W5.c4()) {
                    }
                    pd2Var.n7[i28].h(-1, pd2Var.W5.c4() ? yle.kc : yle.ie, i36);
                    i37 = M2622 / 2;
                    pd2Var.n7[i28].e((-nm.M(z7 ? 35.0f : 22.0f)) - i37, nm.M(9.0f) - i37, M2622, M2622);
                    pd2Var.n7[i28].i(z6 ? nm.M(5.0f) : 0.0f);
                    pd2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                    pd2Var.n7[i28].a(canvas3);
                    if (nd2Var.t != null) {
                    }
                    canvas4 = canvas3;
                    canvas4.restore();
                } else {
                    i32 = i14;
                    j3 = j2;
                    i28 = max;
                    arrayList3 = arrayList5;
                    f15 = f7;
                    i34 = i10;
                    i33 = i12;
                    i29 = i11;
                    i30 = i4;
                    i31 = i3;
                }
                max = i28 + 1;
                i12 = i33;
                i14 = i32;
                f7 = f15;
                i3 = i31;
                i11 = i29;
                arrayList = arrayList3;
                j2 = j3;
                i4 = i30;
                i10 = i34;
                i13 = -1;
            }
            int i55 = i14;
            long j7 = j2;
            float f45 = f7;
            arrayList2 = arrayList;
            int i56 = i10;
            i16 = i4;
            i17 = i3;
            if (arrayList2.isEmpty()) {
                nd2 nd2Var2 = (nd2) h50.g(1, arrayList2);
                int i57 = nd2Var2.b;
                int i58 = nd2Var2.c;
                if (nd2Var2.A != null) {
                    i57 = nm.Y1(wd2Var.N1, nd2Var2.C, i57);
                    i58 = nm.Y1(wd2Var.N1, nd2Var2.D, i58);
                }
                i18 = pd2Var.Gb + i57 + i58;
            } else {
                i18 = 0;
            }
            if (this.s) {
                i19 = 0;
            } else {
                i19 = wd2Var.X2 ? nm.Y1(wd2Var.N1, wd2Var.Z2, pd2Var.T1) : pd2Var.T1;
            }
            if (this.s || this.l == null) {
                i20 = i17;
                i21 = i16;
            } else {
                int M27 = nm.M(f10) + i18;
                int M28 = nm.M(44.33f);
                ar8 ar8Var = this.l;
                gmc gmcVar6 = pd2Var.p5;
                ar8Var.e(((gmcVar6 == null || gmcVar6.public_voters || gmcVar6.multiple_choice) ? yle.C2 : yle.z2).getColor());
                i20 = i17;
                i21 = i16;
                this.l.setBounds(i20, M27, i21, M28 + M27);
                this.l.draw(canvas4);
                if (pd2Var.Eb != null) {
                    canvas4.save();
                    canvas4.translate(i20, M27);
                    pd2Var.Eb.k1(pd2Var);
                    canvas4.restore();
                }
                if ((!pd2Var.c5 && !pd2Var.d5 && !pd2Var.e5) || z8 || this.C) {
                    int color4 = yle.Y1.getColor();
                    if (pd2Var.M2()) {
                        yle.Y1.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.mc : yle.ke));
                    } else {
                        yle.Y1.setColor(pd2Var.h2(pd2Var.W5.c4() ? yle.lc : yle.je));
                    }
                    if (this.C && !z8) {
                        yle.Y1.setAlpha((int) ((255 - i55) * (yle.Y1.getAlpha() / 255.0f)));
                    }
                    float f46 = M27 + i19;
                    canvas4.drawLine((f45 + nm.M(35.0f)) - nm.M(f8), f46, ((f45 + nm.M(35.0f)) + f26) - nm.M(58.0f), f46, yle.Y1);
                    yle.Y1.setColor(color4);
                }
            }
            if (this.s) {
                i18 += i19;
            }
            es8 es8Var2 = this.k;
            float b = es8Var2 == null ? es8Var2.b() : 0.0f;
            float f47 = (Q4 && (uoVar = pd2Var.F3) != null && uoVar.isVisible()) ? 1.0f : 0.0f;
            z2 = pd2Var.x2;
            float f48 = !z2 ? 1.0f : 0.0f;
            if (z2) {
                f12 = b;
                if (pd2Var.E3 != null) {
                    float M29 = ((1.0f - f47) * nm.M(6.0f)) + nm.M(25.0f) + i18;
                    canvas4.save();
                    if (wd2Var.x0) {
                        canvas4.translate(((pd2Var.getBackgroundDrawableRight() + wd2Var.i0) + (pd2Var.getBackgroundDrawableLeft() + wd2Var.h0)) / f8, M29);
                    } else {
                        canvas4.translate((pd2Var.getBackgroundDrawableRight() + pd2Var.getBackgroundDrawableLeft()) / f8, M29);
                    }
                    pd2Var.E3.setBounds(-1, -1, 1, 1);
                    uo uoVar2 = pd2Var.E3;
                    gmc gmcVar7 = pd2Var.p5;
                    uoVar2.u(((gmcVar7 == null || gmcVar7.public_voters || gmcVar7.multiple_choice) ? yle.C2 : yle.z2).getColor());
                    pd2Var.E3.draw(canvas4);
                    canvas4.restore();
                }
            } else {
                int M30 = nm.M((pd2Var.W5.c4() || pd2Var.I6 || pd2Var.M) ? f8 : 8.0f) + pd2Var.getCurrentBackgroundLeft();
                int M31 = nm.M(f10) + i18;
                if (pd2Var.W5.c4()) {
                    yle.G2.setColor(pd2Var.h2(yle.Ib));
                } else {
                    yle.G2.setColor(pd2Var.h2(yle.vd));
                }
                f12 = b;
                pd2Var.P2.set(M30, M31, pd2Var.G2 + M30, nm.M(44.0f) + M31);
                Drawable drawable3 = drawableArr[0];
                if (drawable3 != null && iArr[0] == i56) {
                    drawable3.setBounds(M30 - nm.M(this.b ? 6.0f : 0.0f), M31, pd2Var.G2 + M30, nm.M(44.0f) + M31);
                    drawableArr[0].draw(canvas4);
                }
                if (pd2Var.W5.g4() && (es8Var = this.k) != null) {
                    es8Var.c(pd2Var.h2(pd2Var.W5.c4() ? yle.Ib : yle.vd));
                    this.k.setBounds(i20, M31, i21, nm.M(44.0f) + M31);
                    this.k.d((-nm.M(7.0f)) * f47);
                    this.k.draw(canvas4);
                } else if (pd2Var.u2 != null) {
                    canvas4.save();
                    canvas4.translate(M30 + pd2Var.E2, nm.M(14.5f) + M31);
                    pd2Var.u2.draw(canvas4);
                    canvas4.restore();
                }
            }
            if (!Q4 || pd2Var.F3 == null) {
                f13 = 1.0f;
            } else {
                float M32 = (nm.M(3.0f) * f48) + sh4.z(1.0f, f47, nm.M(6.0f), nm.M(41.0f) + i18);
                canvas4.save();
                if (wd2Var.x0) {
                    canvas4.translate(((pd2Var.getBackgroundDrawableRight() + wd2Var.i0) + (pd2Var.getBackgroundDrawableLeft() + wd2Var.h0)) / f8, M32);
                } else {
                    canvas4.translate((i20 + i21) / f8, M32);
                }
                pd2Var.F3.setBounds(-1, -1, 1, 1);
                uo uoVar3 = pd2Var.F3;
                gmc gmcVar8 = pd2Var.p5;
                uoVar3.u(((gmcVar8 == null || gmcVar8.public_voters || gmcVar8.multiple_choice) ? yle.C2 : yle.z2).getColor());
                f13 = 1.0f;
                su3.b(canvas4, pd2Var.F3, 1.0f - f12);
                canvas4.restore();
            }
            j(j7);
            canvas4.restore();
            if (f12 >= f13) {
                pd2Var.a0(true);
            }
            tb9Var = pd2Var.u3;
            if (tb9Var == null) {
                if ((tb9Var.e || tb9Var.f) && (db7Var = pd2Var.T6) != null) {
                    canvas4.save();
                    canvas4.clipPath(db7Var.n());
                    Paint paint6 = pd2Var.u3.i;
                    dc7 dc7Var2 = pd2Var.W5;
                    int h24 = pd2Var.h2((dc7Var2 == null || !dc7Var2.c4() || pd2Var.W5.t1) ? yle.Fd : yle.Lb);
                    yle.i1();
                    paint6.setColor(yle.q1(0.2f, h24));
                    pd2Var.u3.c(canvas4, pd2Var.r0, pd2Var.x0, db7Var.getBounds(), pd2Var.X1(true));
                    canvas.restore();
                    return;
                }
                return;
            }
            return;
        }
        M = pd2Var2.l7 - pd2Var2.j7;
        compactAvatarColumnWidth = nm.M(11.0f);
        f4 = compactAvatarColumnWidth + M;
        z = wd2Var2.x0;
        if (z) {
        }
        f5 = f4;
        float f252 = pd2Var2.j7;
        if (z) {
        }
        float f262 = f252;
        int M42 = (int) (f5 - nm.M(9.0f));
        float f272 = f5 + f262;
        int M52 = (int) (f272 - nm.M(22.0f));
        if (f <= nm.M(8.0f)) {
        }
        if (pd2Var.r2 == null) {
        }
        qr8Var = this.m;
        if (qr8Var == null) {
        }
        i8 = i6;
        i9 = i;
        f7 = f5;
        int M142 = nm.M(20.0f) + i7 + pd2Var.Gb + this.q + pd2Var.A3 + i5;
        if (pd2Var.k3 == null) {
        }
        if (pd2Var.d5) {
        }
        i11 = i9;
        i12 = i8;
        f10 = 13.0f;
        i13 = -1;
        j2 = j;
        if (drawableArr[r12] != null) {
            if (i40 == 3) {
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
            }
        }
        Q4 = pd2Var.W5.Q4();
        gmc gmcVar32 = pd2Var.p5;
        if (gmcVar32 == null) {
        }
        if (Q4) {
        }
        if (pd2Var.c5) {
        }
        if (this.C) {
        }
        f11 = 255.0f;
        i14 = (int) f11;
        max = Math.max(pd2Var.Y4, (int) r12);
        while (true) {
            i15 = pd2Var.Z4;
            if (i15 == i13) {
            }
            if (max <= Math.min(i15, arrayList.size() - 1)) {
            }
            max = i28 + 1;
            i12 = i33;
            i14 = i32;
            f7 = f15;
            i3 = i31;
            i11 = i29;
            arrayList = arrayList3;
            j2 = j3;
            i4 = i30;
            i10 = i34;
            i13 = -1;
        }
        int i552 = i14;
        long j72 = j2;
        float f452 = f7;
        arrayList2 = arrayList;
        int i562 = i10;
        i16 = i4;
        i17 = i3;
        if (arrayList2.isEmpty()) {
        }
        if (this.s) {
        }
        if (this.s) {
        }
        i20 = i17;
        i21 = i16;
        if (this.s) {
        }
        es8 es8Var22 = this.k;
        if (es8Var22 == null) {
        }
        if (Q4) {
        }
        z2 = pd2Var.x2;
        if (!z2) {
        }
        if (z2) {
        }
        if (Q4) {
        }
        f13 = 1.0f;
        j(j72);
        canvas4.restore();
        if (f12 >= f13) {
        }
        tb9Var = pd2Var.u3;
        if (tb9Var == null) {
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((nd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        ar8 ar8Var = this.l;
        if (ar8Var != null) {
            ar8Var.a.setState(StateSet.NOTHING);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0a25  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0aa2  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0aaa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(dc7 dc7Var, boolean z) {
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
        bf9 bf9Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        nd2 nd2Var;
        Boolean bool;
        qw9 W;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i7;
        bf9 bf9Var2;
        ArrayList arrayList3;
        Object obj3;
        Object obj4;
        int i8;
        TLRPC.PollAnswer pollAnswer;
        boolean z11;
        boolean z12;
        CharSequence charSequence4;
        CharSequence charSequence5;
        byte[] bArr2;
        int i9;
        nd2 nd2Var2;
        int i10;
        float f3;
        boolean z13;
        ArrayList arrayList4;
        int i11;
        boolean contains;
        int i12;
        boolean z14;
        int i13;
        int i14;
        boolean z15;
        boolean z16;
        TLRPC.Message message;
        u3f u3fVar;
        jmc jmcVar;
        CharSequence ellipsize;
        uo uoVar;
        int currentTime;
        int i15;
        TLRPC.Message message2;
        u3f u3fVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i16;
        boolean z17;
        int i17;
        dc7 dc7Var2 = dc7Var;
        pd2 pd2Var = this.a;
        bf9 bf9Var3 = pd2Var.R;
        ArrayList arrayList5 = pd2Var.W4;
        int i18 = pd2Var.g6;
        if (pd2Var.s5 == null) {
            pd2Var.s5 = new are();
        }
        pd2Var.e5 = false;
        pd2Var.C0(0);
        pd2Var.Q9 = true;
        pd2Var.aa = !pd2Var.A6;
        pd2Var.R1 = false;
        int min = Math.min(nm.M(500.0f), dc7Var2.q1());
        pd2Var.j7 = nm.M(31.0f) + min;
        TLRPC.MessageMedia s1 = dc7.s1(dc7Var2.k);
        boolean z18 = s1 instanceof TLRPC.TL_messageMediaPoll;
        if (z18) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s1;
            gmc gmcVar = tL_messageMediaPoll.poll;
            boolean z19 = gmcVar.quiz;
            z5 = gmcVar.public_voters;
            boolean z20 = gmcVar.multiple_choice;
            int i19 = tL_messageMediaPoll.results.total_voters;
            this.H = gmcVar.close_date - ConnectionsManager.getInstance(i18).getCurrentTime() < 60 ? 0.0f : 1.0f;
            gmc gmcVar2 = tL_messageMediaPoll.poll;
            boolean z21 = gmcVar2.closed;
            pd2Var.d5 = z21;
            z2 = z18;
            pd2Var.e5 = dc7Var2.M0;
            this.v = gmcVar2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = gmcVar2.question;
            if (z21) {
                L02 = fj6.L0(2131750613);
            } else {
                boolean z22 = gmcVar2.quiz;
                boolean z23 = gmcVar2.public_voters;
                L02 = z22 ? fj6.L0(z23 ? 2131745976 : 2131754201) : z23 ? fj6.L0(2131746119) : fj6.L0(2131754202);
            }
            L0 = L02;
            pd2Var.p5 = tL_messageMediaPoll.poll;
            jmc jmcVar2 = tL_messageMediaPoll.results;
            pd2Var.q5 = jmcVar2.results;
            pd2Var.r5 = jmcVar2.total_voters;
            CharSequence charSequence6 = dc7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(jmcVar2.solution)) {
                dc7Var2.m0();
                this.d = dc7Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = pd2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = pd2Var.j7 - nm.M(38.0f);
                this.e = M2 - nm.M(18.0f);
                this.f = 0;
                jmc jmcVar3 = tL_messageMediaPoll.results;
                if (jmcVar3 == null || jmcVar3.solution_media == null) {
                    tL_textWithEntities3 = tL_textWithEntities4;
                    i16 = i19;
                    i17 = M2;
                    z17 = z19;
                    z6 = z20;
                    f = 1.0f;
                } else {
                    if (this.n == null) {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                        this.n = new qr8(i18, pd2Var, pd2Var.Dc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(dc7Var2, tL_messageMediaPoll.results.solution_media, dc7Var, i17, mr8.c(-3, dc7Var2.k), !z);
                    qr8 qr8Var = this.n;
                    if (qr8Var.W) {
                        this.f = qr8Var.f(i17);
                    }
                    if (pd2Var.R0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(fj6.L0(2131745977), yle.S2, min - nm.M(30.0f), TextUtils.TruncateAt.END), yle.S2, min - nm.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                ac7 ac7Var = new ac7(dc7Var2, this.d, yle.U2, i17 - nm.M(11.0f));
                pd2Var.w3 = ac7Var;
                int M3 = nm.M(37.0f) + ac7Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + nm.M(14.0f) : 0);
                z3 = false;
                pd2Var.qb = nn.update(0, (View) pd2Var, false, pd2Var.qb, (ArrayList<zb7>) pd2Var.w3.f);
            } else {
                tL_textWithEntities3 = tL_textWithEntities4;
                i16 = i19;
                z17 = z19;
                z6 = z20;
                z3 = false;
                f = 1.0f;
            }
            tL_textWithEntities = tL_textWithEntities3;
            i = i16;
            z4 = z17;
        } else {
            z2 = z18;
            f = 1.0f;
            this.H = 1.0f;
            pd2Var.d5 = false;
            this.v = false;
            hvc hvcVar = ((TLRPC.TL_messageMediaToDo) s1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = hvcVar.title;
            L0 = fj6.L0((!hvcVar.others_can_complete || dc7Var2.D0() == t9f.h(i18).e()) ? 2131748069 : 2131748194);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (dc7Var2.M2 && (message2 = dc7Var2.k) != null && (u3fVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = u3fVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        pd2Var.c5 = dc7Var2.j5();
        this.w = dc7Var2.Q2();
        float f4 = f;
        this.x = uvg.a(rs8.a(dc7Var2), 7);
        if (pd2Var.c5) {
            dc7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = oz3.l(new SpannableStringBuilder(tL_textWithEntities.text), yle.I2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable Q5 = dc7.Q5(l, arrayList6, yle.I2.getFontMetricsInt(), true);
            dc7.a(Q5, tL_textWithEntities.entities, pd2Var.W5.c4());
            charSequence = Q5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, yle.I2, (nm.M(2.0f) + min) - (pd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        pd2Var.r2 = staticLayout;
        pd2Var.pb = nn.update(0, (View) pd2Var, false, pd2Var.pb, staticLayout);
        StaticLayout staticLayout2 = pd2Var.r2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i21 = 0; i21 < lineCount; i21++) {
                f2 = 0.0f;
                if (pd2Var.r2.getLineLeft(i21) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, yle.N2, min, truncateAt), yle.N2, (nm.M(2.0f) + min) - (pd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        pd2Var.k3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = fj6.a0;
            if (!z8) {
                i15 = 0;
                if (z25) {
                    pd2Var.m3 = -((int) Math.ceil(pd2Var.k3.getLineLeft(0)));
                }
                pd2Var.m3 = i15;
            } else if (z25) {
                i15 = 0;
                pd2Var.m3 = i15;
            } else {
                pd2Var.m3 = (int) Math.ceil(r7 - pd2Var.k3.getLineWidth(0));
            }
        }
        int M4 = min - nm.M(dc7Var2.c4() ? 28.0f : 8.0f);
        float f5 = f2;
        if (pd2Var.p6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? yle.C2 : yle.z2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) s1;
                ellipsize = (pd2Var.W5.c4() || pd2Var.W5.D0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? fj6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(dc7.C0(tL_messageMediaToDo2))) : fj6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(dc7.C0(tL_messageMediaToDo2)), gj3.k(t9f.w0, pd2Var.W5.d1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? fj6.L0(2131747665) : fj6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? fj6.L0(2131747666) : fj6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!pd2Var.d5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) s1;
                int i22 = tL_messageMediaPoll2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    gmc gmcVar3 = tL_messageMediaPoll2.poll;
                    boolean z26 = gmcVar3.hide_results_until_close && !gmcVar3.creator;
                    yz2 yz2Var = this.j;
                    if (yz2Var == null) {
                        yz2Var = new yz2(new k61(this, z26, (byte) 3));
                        this.j = yz2Var;
                    }
                    z9 = z5;
                    yz2Var.a(currentTime);
                    uo uoVar2 = pd2Var.F3;
                    if (uoVar2 == null) {
                        uo uoVar3 = new uo(false, true, true);
                        pd2Var.F3 = uoVar3;
                        uoVar3.setCallback(pd2Var);
                        uoVar2 = pd2Var.F3;
                        uoVar2.b = 17;
                        uoVar2.N = nm.q.x;
                    }
                    uoVar2.w(nm.M(11.0f));
                    pd2Var.F3.u(((z9 || z6) ? yle.C2 : yle.z2).getColor());
                    pd2Var.F3.t(fj6.M(currentTime, z26), !z, true);
                    uoVar = pd2Var.E3;
                    if (uoVar == null) {
                        uo uoVar4 = new uo(false, true, true);
                        pd2Var.E3 = uoVar4;
                        uoVar4.setCallback(pd2Var);
                        uoVar = pd2Var.E3;
                        uoVar.b = 17;
                        uoVar.N = nm.q.x;
                    }
                    uoVar.w(nm.M(13.0f));
                    pd2Var.E3.u(((!z9 || z6) ? yle.C2 : yle.z2).getColor());
                    pd2Var.E3.t(ellipsize, !z, true);
                    pd2Var.D3 = null;
                }
            }
            z9 = z5;
            yz2 yz2Var2 = this.j;
            if (yz2Var2 != null) {
                yz2Var2.b();
            }
            pd2Var.F3 = null;
            uoVar = pd2Var.E3;
            if (uoVar == null) {
            }
            uoVar.w(nm.M(13.0f));
            pd2Var.E3.u(((!z9 || z6) ? yle.C2 : yle.z2).getColor());
            pd2Var.E3.t(ellipsize, !z, true);
            pd2Var.D3 = null;
        }
        pd2Var.n3(dc7Var2);
        e(z24 ? 30 : mk7.w1(i18).r4.Y.f());
        if (!z2 || (jmcVar = ((TLRPC.TL_messageMediaPoll) s1).results) == null) {
            ke0 ke0Var = this.I;
            if (ke0Var != null) {
                ke0Var.d(null, false);
            }
        } else {
            ke0 ke0Var2 = this.I;
            if (ke0Var2 != null) {
                ke0Var2.d(jmcVar.recent_voters, !z);
            }
        }
        if (!this.B && pd2Var.f5 && pd2Var.g5) {
            try {
                pd2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = pd2Var.R0 && (pd2Var.f5 || pd2Var.h5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = pd2Var.V4;
        ArrayList arrayList8 = new ArrayList();
        if (arrayList5.isEmpty()) {
            arrayList = arrayList7;
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList(arrayList5);
            int size = arrayList5.size();
            int i23 = 0;
            while (i23 < size) {
                Object obj5 = arrayList5.get(i23);
                i23++;
                nd2 nd2Var3 = (nd2) obj5;
                nd2Var3.b();
                pd2 pd2Var2 = nd2Var3.E;
                nn.release(pd2Var2, nd2Var3.r);
                nd2Var3.r = null;
                nn.release(pd2Var2, nd2Var3.B);
                nd2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = pd2Var.R0 && (pd2Var.c5 || pd2Var.d5 || pd2Var.e5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    nd2 nd2Var4 = (nd2) arrayList2.get(i24);
                    int i25 = nd2Var4.f;
                    nd2Var4.d = (int) Math.ceil(((nd2Var4.d - i25) * this.r) + i25);
                    float f7 = nd2Var4.h;
                    nd2Var4.g = ((nd2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            pd2Var.f5 = false;
            pd2Var.j5 = -1;
            oha B = oha.B(i18);
            dc7 dc7Var3 = pd2Var.W5;
            bArr = dc7Var3 == null ? null : (byte[]) B.w.get("poll_" + dc7Var3.I1());
        }
        int i26 = dc7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = pd2Var.r2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            pd2Var.z1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) s1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    qr8 qr8Var2 = new qr8(i18, pd2Var, pd2Var.Dc, false);
                    this.m = qr8Var2;
                    qr8Var2.b.q0(pd2Var.W0);
                }
                int M5 = ((pd2Var.j7 - nm.M(13.0f)) - nm.M(2.0f)) - nm.M(2.0f);
                arrayList3 = arrayList2;
                bf9Var = bf9Var3;
                i2 = min;
                obj3 = nn.class;
                obj4 = lz3.class;
                this.m.o(dc7Var2, tL_messageMediaPoll3.attached_media, dc7Var, M5, mr8.c(-2, dc7Var2.k), !z);
                qr8 qr8Var3 = this.m;
                if (qr8Var3.W) {
                    this.o = M5;
                    int f8 = qr8Var3.f(M5);
                    this.p = f8;
                    int M6 = nm.M(4.0f) + nm.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (pd2Var.R0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                bf9Var = bf9Var3;
                i2 = min;
                obj3 = nn.class;
                obj4 = lz3.class;
            }
            hre.b(tL_messageMediaPoll3.poll, t9f.h(i18).e());
            gmc gmcVar4 = tL_messageMediaPoll3.poll;
            ArrayList<TLRPC.PollAnswer> arrayList9 = gmcVar4.shuffled_answers;
            if (arrayList9 == null) {
                arrayList9 = gmcVar4.answers;
            }
            ArrayList<TLRPC.PollAnswer> arrayList10 = arrayList9;
            int size3 = gmcVar4.answers.size();
            int i28 = 0;
            while (true) {
                if (i28 >= size3) {
                    break;
                }
                if (tL_messageMediaPoll3.poll.answers.get(i28).media != null) {
                    this.u = true;
                    break;
                }
                i28++;
            }
            int size4 = arrayList10.size();
            byte[] bArr3 = bArr;
            int i29 = 0;
            int i30 = 0;
            boolean z28 = false;
            int i31 = 0;
            while (i29 < size4) {
                TLRPC.PollAnswer pollAnswer2 = arrayList10.get(i29);
                int i32 = size4;
                dc7 dc7Var4 = pd2Var.W5;
                int i33 = i29;
                if (!dc7Var4.M2 || (message = dc7Var4.k) == null || (u3fVar = message.translatedPoll) == null) {
                    i8 = i30;
                } else {
                    ArrayList arrayList11 = u3fVar.b;
                    int size5 = arrayList11.size();
                    i8 = i30;
                    int i34 = 0;
                    while (i34 < size5) {
                        Object obj6 = arrayList11.get(i34);
                        i34++;
                        ArrayList arrayList12 = arrayList11;
                        TLRPC.PollAnswer pollAnswer3 = (TLRPC.PollAnswer) obj6;
                        int i35 = size5;
                        if (Arrays.equals(pollAnswer3.option, pollAnswer2.option)) {
                            pollAnswer = pollAnswer3;
                            z11 = true;
                            break;
                        } else {
                            size5 = i35;
                            arrayList11 = arrayList12;
                        }
                    }
                }
                pollAnswer = pollAnswer2;
                z11 = false;
                int i36 = i31;
                CharSequence n = oz3.n(new SpannableStringBuilder(pollAnswer.text.text), yle.I2.getFontMetricsInt(), false, null, 0, 1.0f, i36);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable R5 = dc7.R5(n, arrayList13, yle.J2.getFontMetricsInt(), true, 1.2f, i36);
                    z12 = z11;
                    dc7.a(R5, pollAnswer.text.entities, pd2Var.W5.c4());
                    charSequence4 = R5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((nn[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((lz3[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i31 = i36 + i9;
                if (arrayList != null) {
                    for (int i37 = 0; i37 < arrayList.size(); i37++) {
                        TLRPC.PollAnswer pollAnswer4 = ((nd2) arrayList.get(i37)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((nd2) arrayList.get(i37)).s.option, pollAnswer.option))) {
                            nd2Var2 = (nd2) arrayList.get(i37);
                            break;
                        }
                    }
                }
                nd2Var2 = null;
                nd2 nd2Var5 = new nd2(pd2Var);
                if (nd2Var2 != null) {
                    nd2Var5.v = nd2Var2.v;
                    nd2Var5.w = nd2Var2.w;
                    nd2Var5.x = nd2Var2.x;
                    nd2Var2.x = null;
                } else {
                    int h2 = pd2Var.h2(yle.c6);
                    nd2Var5.v = h2;
                    nd2Var5.w = yle.W(h2, 0, 0);
                }
                if (nd2Var5.x == null) {
                    nd2Var5.x = new or8(i18, pd2Var);
                }
                String c = mr8.c(pollAnswer.unshuffled_index, dc7Var2.k);
                or8 or8Var = nd2Var5.x;
                or8Var.f = this.u;
                nd2 nd2Var6 = nd2Var2;
                TLRPC.PollAnswer pollAnswer5 = pollAnswer;
                byte[] bArr4 = bArr2;
                ArrayList arrayList14 = arrayList;
                ArrayList<TLRPC.PollAnswer> arrayList15 = arrayList10;
                int i38 = i8;
                Object obj7 = obj3;
                int i39 = height;
                int i40 = i18;
                boolean z29 = z12;
                Object obj8 = obj4;
                dc7Var2 = dc7Var;
                or8Var.g(dc7Var2, pollAnswer.media, dc7Var, c, !z);
                if (pd2Var.R0) {
                    nd2Var5.a();
                }
                nd2Var5.w.setCallback(pd2Var);
                nd2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, yle.J2, i2 - nm.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                nd2Var5.p = staticLayout5;
                nd2Var5.o = false;
                nd2Var5.r = nn.update(0, (View) pd2Var, false, nd2Var5.r, staticLayout5);
                nd2Var5.b = nm.M(52.0f) + i39;
                nd2Var5.c = nd2Var5.p.getHeight();
                nd2Var5.u = z29;
                if (nd2Var6 != null && nd2Var6.u != z29) {
                    StaticLayout staticLayout6 = nd2Var6.p;
                    nd2Var5.A = staticLayout6;
                    nd2Var5.B = nn.update(0, (View) pd2Var, false, nd2Var5.B, staticLayout6);
                    nd2Var5.C = nd2Var6.b;
                    nd2Var5.D = nd2Var6.c;
                }
                arrayList5.add(nd2Var5);
                arrayList8.add(nd2Var5);
                int v = y69.v(26.66f, nd2Var5.c, i39);
                int lineCount2 = nd2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? nd2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && nd2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - nm.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i41 = 0;
                    while (i41 < size6) {
                        hmc hmcVar = tL_messageMediaPoll3.results.results.get(i41);
                        int i42 = v;
                        int i43 = size6;
                        if (Arrays.equals(nd2Var5.s.option, hmcVar.option)) {
                            or8 or8Var2 = nd2Var5.x;
                            if (or8Var2 != null) {
                                boolean z31 = !pd2Var.p6 && (pd2Var.c5 || pd2Var.e5 || pd2Var.d5 || (this.x && (!this.v || this.w)));
                                or8Var2.H.a(z31, (nd2Var6 == null || z) ? false : true);
                                or8 or8Var3 = nd2Var5.x;
                                int i44 = hmcVar.voters;
                                if (nd2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                or8Var3.i(i44, z16);
                                nd2Var5.x.h(hmcVar.recent_voters, (nd2Var6 == null || z) ? false : true);
                                float e = nd2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) nm.M(10.0f)) > e;
                                nd2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i12 = i42;
                                } else {
                                    nd2Var5.c = nm.M(22.0f) + nd2Var5.c;
                                    i12 = nm.M(22.0f) + i42;
                                }
                                z14 = true;
                            } else {
                                i12 = i42;
                                z14 = false;
                            }
                            nd2Var5.i = hmcVar.chosen;
                            int i45 = hmcVar.voters;
                            nd2Var5.j = i45;
                            nd2Var5.l = hmcVar.correct;
                            if ((pd2Var.c5 || pd2Var.d5 || pd2Var.e5 || (this.x && (!this.v || this.w))) && (i13 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = mvh.a(i45 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                nd2Var5.d = i14;
                                nd2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                nd2Var5.d = 0;
                                nd2Var5.e = f3;
                                i14 = 0;
                            }
                            if (i38 == 0) {
                                i38 = i14;
                            } else if (i14 != 0 && i38 != i14) {
                                z28 = true;
                            }
                            i27 -= i14;
                            i10 = i12;
                            z13 = z14;
                            i30 = i38;
                            if (!z13) {
                                nd2Var5.x.H.a(false, (nd2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i46 = 0;
                                while (i46 < size7) {
                                    arrayList4 = arrayList3;
                                    nd2 nd2Var7 = (nd2) arrayList4.get(i46);
                                    if (Arrays.equals(nd2Var5.s.option, nd2Var7.s.option)) {
                                        nd2Var5.f = nd2Var7.d;
                                        nd2Var5.h = nd2Var7.g;
                                        nd2Var5.k = nd2Var7.i;
                                        break;
                                    }
                                    i46++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = nd2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i33;
                                        pd2Var.j5 = i11;
                                        pd2Var.f5 = true;
                                        pd2Var.g5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i33;
                                    }
                                    if (pd2Var.c5 || this.w || !this.v) {
                                        contains = pd2Var.W5.x1.contains(nd2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = pd2Var.n7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        pd2Var.n7[i11].g(nd2Var5.i, false);
                                    }
                                    pd2Var.n7[i11].e = 0.85f;
                                    i29 = i11 + 1;
                                    arrayList3 = arrayList4;
                                    f5 = f3;
                                    size4 = i32;
                                    i18 = i40;
                                    obj3 = obj7;
                                    obj4 = obj8;
                                    arrayList = arrayList14;
                                    height = i10;
                                    arrayList10 = arrayList15;
                                    f4 = 1.0f;
                                }
                            }
                            i11 = i33;
                            bArr3 = bArr4;
                            if (pd2Var.c5) {
                            }
                            contains = pd2Var.W5.x1.contains(nd2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = pd2Var.n7;
                            if (contains) {
                            }
                            pd2Var.n7[i11].e = 0.85f;
                            i29 = i11 + 1;
                            arrayList3 = arrayList4;
                            f5 = f3;
                            size4 = i32;
                            i18 = i40;
                            obj3 = obj7;
                            obj4 = obj8;
                            arrayList = arrayList14;
                            height = i10;
                            arrayList10 = arrayList15;
                            f4 = 1.0f;
                        } else {
                            i41++;
                            v = i42;
                            size6 = i43;
                            f4 = 1.0f;
                        }
                    }
                }
                i10 = v;
                f3 = f5;
                z13 = false;
                i30 = i38;
                if (!z13) {
                }
                if (arrayList3 != null) {
                }
                arrayList4 = arrayList3;
                if (bArr4 != null) {
                }
                i11 = i33;
                bArr3 = bArr4;
                if (pd2Var.c5) {
                }
                contains = pd2Var.W5.x1.contains(nd2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = pd2Var.n7;
                if (contains) {
                }
                pd2Var.n7[i11].e = 0.85f;
                i29 = i11 + 1;
                arrayList3 = arrayList4;
                f5 = f3;
                size4 = i32;
                i18 = i40;
                obj3 = obj7;
                obj4 = obj8;
                arrayList = arrayList14;
                height = i10;
                arrayList10 = arrayList15;
                f4 = 1.0f;
            }
            int i47 = i18;
            ArrayList arrayList16 = arrayList;
            int i48 = height;
            id2 id2Var = pd2Var.Eb;
            if (id2Var == null || !id2Var.X() || !tL_messageMediaPoll3.poll.open_answers || pd2Var.d5 || dc7Var2.r1 || dc7Var2.x3() || tL_messageMediaPoll3.poll.answers.size() >= mk7.w1(i47).r4.Y.f()) {
                height = i48;
            } else {
                if (this.l == null) {
                    ar8 ar8Var = new ar8(pd2Var.getContext(), pd2Var.Dc);
                    this.l = ar8Var;
                    ar8Var.setCallback(pd2Var);
                    ar8Var.a.setCallback(pd2Var);
                }
                this.s = true;
                id2 id2Var2 = pd2Var.Eb;
                int P = id2Var2 != null ? id2Var2.P(pd2Var) : 0;
                boolean z33 = P > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(nm.M(44.33f), P);
                pd2Var.T1 = max;
                height = i48 + max;
            }
            int size8 = arrayList16.size();
            int i49 = 0;
            while (i49 < size8) {
                Object obj9 = arrayList16.get(i49);
                i49++;
                nd2 nd2Var8 = (nd2) obj9;
                nd2Var8.b();
                nd2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = nn.class;
            Object obj11 = lz3.class;
            bf9Var = bf9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (s1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) s1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i50 = height;
                int i51 = 0;
                int i52 = 0;
                while (i51 < size9) {
                    gvc gvcVar = tL_messageMediaToDo3.todo.list.get(i51);
                    int i53 = i52;
                    CharSequence n2 = oz3.n(new SpannableStringBuilder(gvcVar.title.text), yle.I2.getFontMetricsInt(), false, null, 0, 1.0f, i53);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = gvcVar.title.entities;
                    if (arrayList18 != null) {
                        Spannable R52 = dc7.R5(n2, arrayList18, yle.J2.getFontMetricsInt(), true, 1.2f, i53);
                        dc7.a(R52, gvcVar.title.entities, pd2Var.W5.c4());
                        charSequence2 = R52;
                    } else {
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i4 = size9;
                        i5 = i51;
                        obj = obj10;
                        i6 = ((nn[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((lz3[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
                    } else {
                        i4 = size9;
                        i5 = i51;
                        obj = obj10;
                        obj2 = obj11;
                        i6 = 0;
                    }
                    i52 = i53 + i6;
                    if (arrayList17 != null) {
                        for (int i54 = 0; i54 < arrayList17.size(); i54++) {
                            nd2Var = (nd2) arrayList17.get(i54);
                            gvc gvcVar2 = nd2Var.t;
                            if (gvcVar2 == gvcVar || (gvcVar2 != null && gvcVar2.id == gvcVar.id)) {
                                break;
                            }
                        }
                    }
                    nd2Var = null;
                    Boolean E = oha.B(i18).E(dc7Var2, gvcVar);
                    nd2 nd2Var9 = new nd2(pd2Var);
                    nd2Var9.q = nd2Var != null ? nd2Var.q : null;
                    if (nd2Var != null) {
                        nd2Var9.v = nd2Var.v;
                        W = nd2Var.w;
                        nd2Var9.w = W;
                        bool = E;
                    } else {
                        int h22 = pd2Var.h2(yle.c6);
                        nd2Var9.v = h22;
                        bool = E;
                        W = yle.W(h22, 0, 0);
                        nd2Var9.w = W;
                    }
                    W.setCallback(pd2Var);
                    if (nd2Var != null) {
                        nd2Var9.y = nd2Var.y;
                        nd2Var9.z = nd2Var.z;
                        nd2Var.y = null;
                        nd2Var.z = null;
                    }
                    if (nd2Var9.y == null) {
                        nd2Var9.y = new sd0();
                    }
                    if (nd2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(pd2Var);
                        nd2Var9.z = imageReceiver;
                        imageReceiver.o0(nm.M(20.0f));
                    }
                    if (pd2Var.R0) {
                        nd2Var9.a();
                    }
                    nd2Var9.i = false;
                    if (tL_messageMediaToDo3.completions.isEmpty()) {
                        obj10 = obj;
                    } else {
                        ArrayList<evc> arrayList19 = tL_messageMediaToDo3.completions;
                        int size10 = arrayList19.size();
                        obj10 = obj;
                        int i55 = 0;
                        while (i55 < size10) {
                            evc evcVar = arrayList19.get(i55);
                            int i56 = i55 + 1;
                            ArrayList<evc> arrayList20 = arrayList19;
                            evc evcVar2 = evcVar;
                            int i57 = size10;
                            if (evcVar2.id == gvcVar.id) {
                                nd2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject f22 = mk7.w1(i18).f2(gj3.n(evcVar2.completed_by));
                                nd2Var9.y.n(f22);
                                nd2Var9.z.S(f22, nd2Var9.y, null);
                                nd2Var9.q = new mie(gj3.l(f22), 12.0f);
                                break;
                            }
                            i55 = i56;
                            arrayList19 = arrayList20;
                            size10 = i57;
                        }
                    }
                    obj11 = obj2;
                    tL_messageMediaToDo = tL_messageMediaToDo3;
                    if (bool != null) {
                        nd2Var9.i = bool.booleanValue();
                    }
                    if (!nd2Var9.i || dc7Var2.q()) {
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
                    nd2Var9.t = gvcVar;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, yle.J2, i2 - nm.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    nd2Var9.p = staticLayout7;
                    nd2Var9.r = nn.update(0, (View) pd2Var, false, nd2Var9.r, staticLayout7);
                    nd2Var9.b = nm.M(52.0f) + i50;
                    nd2Var9.c = nd2Var9.p.getHeight();
                    nd2Var9.u = false;
                    if (nd2Var != null && nd2Var.u) {
                        StaticLayout staticLayout8 = nd2Var.p;
                        nd2Var9.A = staticLayout8;
                        nd2Var9.B = nn.update(0, (View) pd2Var, false, nd2Var9.B, staticLayout8);
                        nd2Var9.C = nd2Var.b;
                        nd2Var9.D = nd2Var.c;
                    }
                    arrayList5.add(nd2Var9);
                    arrayList8.add(nd2Var9);
                    i50 = y69.v(26.66f, nd2Var9.c, i50);
                    pd2Var.n7[i5].g(nd2Var9.i, !z);
                    pd2Var.n7[i5].e = 1.0f;
                    i51 = i5 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i58 = 0;
                while (i58 < size11) {
                    Object obj12 = arrayList17.get(i58);
                    i58++;
                    nd2 nd2Var10 = (nd2) obj12;
                    ImageReceiver imageReceiver2 = nd2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.J();
                        nd2Var10.z = null;
                    }
                }
                height = i50;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = pd2Var.j7 - nm.M(76.0f);
        int size12 = arrayList5.size();
        for (int i59 = 0; i59 < size12; i59++) {
            ((nd2) arrayList5.get(i59)).g = Math.max(nm.M(5.0f) / M8, r6.d / 100.0f);
        }
        pd2Var.setMessageObjectInternal(dc7Var2);
        this.b = false;
        if (!pd2Var.p6 || pd2Var.x2) {
            this.b = true;
            M = nm.M(13.0f) + height;
        } else {
            M = height - nm.M(10.0f);
        }
        int M9 = nm.M(73.0f);
        int i60 = pd2Var.Gb;
        pd2Var.y0 = M9 + i60 + M;
        if (pd2Var.L) {
            pd2Var.Gb = i60 - nm.M(1.0f);
        }
        pd2Var.H2 = false;
        if (z9 || z6) {
            int i61 = 0;
            int i62 = 0;
            i7 = 3;
            while (i61 < 3) {
                i62 = Math.max(i62, (int) Math.ceil(yle.G2.measureText(i61 == 0 ? fj6.L0(2131746641) : i61 == 1 ? fj6.L0(2131746687) : fj6.L0(2131747666))));
                i61++;
            }
            int extraTimeX = pd2Var.getExtraTimeX() + pd2Var.ia + (dc7Var2.c4() ? nm.M(20.0f) : 0);
            bf9Var.getClass();
            bf9Var2 = bf9Var;
            if (bf9Var2.p && !pd2Var.J2() && extraTimeX >= ((pd2Var.j7 - nm.M(76.0f)) - i62) / 2) {
                pd2Var.y0 = nm.M(18.0f) + pd2Var.y0;
                pd2Var.H2 = true;
            }
        } else {
            bf9Var2 = bf9Var;
            i7 = 3;
        }
        bf9Var2.getClass();
        if (bf9Var2.p) {
            return;
        }
        bf9Var2.o(i2, i7);
        pd2Var.y0 = y69.v(12.0f, bf9Var2.m, pd2Var.y0);
        int extraTimeX2 = pd2Var.getExtraTimeX() + pd2Var.ia + (dc7Var2.c4() ? nm.M(20.0f) : 0);
        if (pd2Var.J2() || extraTimeX2 < (pd2Var.j7 - nm.M(24.0f)) - bf9Var2.r) {
            return;
        }
        pd2Var.y0 = nm.M(16.0f) + pd2Var.y0;
        bf9Var2.k -= nm.M(16.0f);
    }

    public final void j(long j) {
        ke0 ke0Var;
        dc7 dc7Var;
        pd2 pd2Var = this.a;
        ArrayList arrayList = pd2Var.W4;
        if (pd2Var.f5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = pd2Var.n5 + j;
            pd2Var.n5 = f;
            if (f >= 500.0f) {
                pd2Var.n5 = 500.0f;
                f = 500.0f;
            }
            if (pd2Var.m5) {
                pd2Var.k5 = (nm.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                pd2Var.k5 = 4.0f - ((1.0f - nm.F.getInterpolation(f / 500.0f)) * (pd2Var.l5 ? 360 : ex7.s4));
            }
            if (pd2Var.n5 == 500.0f) {
                boolean z = pd2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    pd2Var.k5 = -266.0f;
                }
                pd2Var.m5 = !z;
                if (pd2Var.l5) {
                    pd2Var.l5 = false;
                }
                pd2Var.n5 = 0.0f;
            }
            pd2Var.invalidate();
        }
        if (!pd2Var.x5 || ((dc7Var = pd2Var.W5) != null && dc7Var.L0)) {
            float f2 = pd2Var.y5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                pd2Var.y5 = f3;
                if (f3 < 0.0f) {
                    pd2Var.y5 = 0.0f;
                }
                pd2Var.invalidate();
            }
        } else {
            float f4 = pd2Var.y5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                pd2Var.y5 = f5;
                if (f5 > 1.0f) {
                    pd2Var.y5 = 1.0f;
                }
                pd2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = pd2Var.X4 + j;
            pd2Var.X4 = f6;
            if (f6 >= 300.0f) {
                pd2Var.X4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = nm.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                pd2Var.f5 = false;
                if (pd2Var.h5 && pd2Var.i5 && (ke0Var = this.I) != null) {
                    ke0Var.d(null, false);
                }
                pd2Var.h5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((nd2) arrayList.get(i)).k = false;
                }
            }
            pd2Var.invalidate();
        }
    }
}
