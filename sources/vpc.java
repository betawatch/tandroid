// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vpc {
    public final kj8 a;
    public shb b;
    public String c;
    public boolean d;
    public ud1 e;
    public c68 f;
    public ArrayList g;
    public phb h;
    public boolean i;
    public float j;
    public final aua k = new aua(this, (byte) 12);

    public vpc(kj8 kj8Var) {
        this.a = kj8Var;
    }

    public static boolean a(ab7 ab7Var, long j) {
        return (ab7Var == null || ab7Var.k == null || j == 0 || ab7Var.f1() <= 0 || ab7Var.r1) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, qhb qhbVar, ab7 ab7Var) {
        String str;
        String str2 = null;
        qhb qhbVar2 = (qhbVar == null || DictationAsr.J(i)) ? qhbVar : null;
        String c = qhbVar2 == null ? null : qhbVar2.c();
        if (TextUtils.equals(c, this.c)) {
            return;
        }
        d();
        shb shbVar = this.b;
        if (shbVar != null) {
            shbVar.f();
            this.b = null;
        }
        this.c = c;
        kj8 kj8Var = this.a;
        if (qhbVar2 != null) {
            shb[] shbVarArr = new shb[1];
            long j = (ab7Var == null || ab7Var.F0() == null) ? 0L : ab7Var.F0().id;
            d3c d3cVar = new d3c(kj8Var, (byte) 11);
            if (a(ab7Var, j)) {
                String str3 = ab7Var.k.videoSpeechLanguage;
                String str4 = j + "|" + lj7.e1().getInt("videoCaptionsEpoch", 0) + "|";
                if (str3 == null || !str3.startsWith(str4)) {
                    str = null;
                    shb shbVar2 = new shb(qhbVar2, d3cVar, str, new fg(i, j, ab7Var), new hlc(this, shbVarArr, (byte) 12));
                    this.b = shbVar2;
                    shbVarArr[0] = shbVar2;
                    shbVar2.d = 1;
                    if (a(ab7Var, j)) {
                        zl7 a0 = zl7.a0(i);
                        long B0 = ab7.B0(ab7Var.k);
                        int f1 = ab7Var.f1();
                        shb shbVar3 = this.b;
                        upc upcVar = new upc(a0, B0, f1, j);
                        shbVar3.o = upcVar;
                        shbVar3.q = false;
                        a0.a.b(new me2(a0, B0, f1, j, new vec((Object) shbVar3, (Object) upcVar, SystemClock.elapsedRealtime(), (byte) 9)));
                    }
                } else {
                    str2 = str3.substring(str4.length());
                }
            }
            str = str2;
            shb shbVar22 = new shb(qhbVar2, d3cVar, str, new fg(i, j, ab7Var), new hlc(this, shbVarArr, (byte) 12));
            this.b = shbVar22;
            shbVarArr[0] = shbVar22;
            shbVar22.d = 1;
            if (a(ab7Var, j)) {
            }
        }
        kj8Var.a();
    }

    public final void c() {
        shb shbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (shbVar = this.b) == null || shbVar.f == null) {
            return;
        }
        this.d = true;
        c68 c68Var = this.f;
        if (c68Var == null) {
            c68 c68Var2 = new c68(photoViewer.f0.getContext(), (byte) 1);
            this.f = c68Var2;
            c68Var2.setEnabled(false);
            this.f.setFocusable(false);
            this.f.setClickable(false);
            this.f.setBackgroundColor(0);
            this.f.setTextSize(1, 16.0f);
            this.f.setTypeface(bm.o());
            this.f.setGravity(17);
            this.f.setTextAlignment(4);
            this.f.setHorizontallyScrolling(false);
            this.f.setMaxLines(3);
            this.f.setBreakStrategy(2);
            this.f.setHyphenationFrequency(0);
            this.f.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            this.f.setFrameColor(2130706432);
            this.f.setTextColor(-1);
            this.f.setTallFrame(true);
            this.f.setAlpha(0.0f);
            this.f.setImportantForAccessibility(2);
            tl8 tl8Var = photoViewer.f0;
            c68 c68Var3 = this.f;
            dm8 dm8Var = photoViewer.i3;
            tl8Var.addView(c68Var3, dm8Var != null ? tl8Var.indexOfChild(dm8Var) : -1, h3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (c68Var.getParent() == null) {
            tl8 tl8Var2 = photoViewer.f0;
            c68 c68Var4 = this.f;
            dm8 dm8Var2 = photoViewer.i3;
            tl8Var2.addView(c68Var4, dm8Var2 != null ? tl8Var2.indexOfChild(dm8Var2) : -1, h3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        shb shbVar2 = this.b;
        this.j = 0.0f;
        f();
        Context context = this.f.getContext();
        tl8 tl8Var3 = photoViewer.f0;
        yxb yxbVar = photoViewer.w2;
        lp3 lp3Var = shbVar2.f;
        ud1 ud1Var = new ud1(context, tl8Var3, yxbVar, lp3Var == null ? "" : zp3.t(lp3Var.s()), new hlc(this, shbVar2, (byte) 13));
        this.e = ud1Var;
        shbVar2.n(0L, 0L, new bn9(this, ud1Var, shbVar2, (byte) 16));
        c68 c68Var5 = this.f;
        aua auaVar = this.k;
        c68Var5.removeCallbacks(auaVar);
        this.f.postOnAnimation(auaVar);
    }

    public final void d() {
        shb shbVar = this.b;
        if (shbVar != null) {
            shbVar.o();
        }
        ud1 ud1Var = this.e;
        if (ud1Var != null) {
            ud1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        c68 c68Var = this.f;
        if (c68Var != null) {
            c68Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void e() {
        shb shbVar = this.b;
        if (shbVar == null || shbVar.f == null) {
            return;
        }
        if (this.d) {
            lj7.e1().edit().putBoolean("asr_video_captions", false).apply();
            d();
        } else {
            lj7.e1().edit().putBoolean("asr_video_captions", true).apply();
            c();
        }
        this.a.a();
    }

    public final void f() {
        PhotoViewer photoViewer = this.a.a;
        float min = (Math.min((photoViewer.f0.getWidth() > 0 ? photoViewer.f0.getWidth() : bm.q.x) - bm.M(32.0f), bm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min == this.j || min <= 0.0f) {
            return;
        }
        this.j = min;
        this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
        TextPaint textPaint = new TextPaint(this.f.getPaint());
        shb shbVar = this.b;
        if (shbVar != null) {
            shbVar.m(new rd1(textPaint, (byte) 1), min * 0.96f, 2);
        }
    }
}
