// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xpc {
    public final lj8 a;
    public vhb b;
    public String c;
    public boolean d;
    public ud1 e;
    public d68 f;
    public ArrayList g;
    public shb h;
    public boolean i;
    public float j;
    public final bua k = new bua(this, (byte) 12);

    public xpc(lj8 lj8Var) {
        this.a = lj8Var;
    }

    public static boolean a(bb7 bb7Var, long j) {
        return (bb7Var == null || bb7Var.k == null || j == 0 || bb7Var.f1() <= 0 || bb7Var.r1) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, thb thbVar, bb7 bb7Var) {
        String str;
        String str2 = null;
        thb thbVar2 = (thbVar == null || DictationAsr.K(i)) ? thbVar : null;
        String c = thbVar2 == null ? null : thbVar2.c();
        if (TextUtils.equals(c, this.c)) {
            return;
        }
        d();
        vhb vhbVar = this.b;
        if (vhbVar != null) {
            vhbVar.f();
            this.b = null;
        }
        this.c = c;
        lj8 lj8Var = this.a;
        if (thbVar2 != null) {
            vhb[] vhbVarArr = new vhb[1];
            long j = (bb7Var == null || bb7Var.F0() == null) ? 0L : bb7Var.F0().id;
            f3c f3cVar = new f3c(lj8Var, (byte) 11);
            if (a(bb7Var, j)) {
                String str3 = bb7Var.k.videoSpeechLanguage;
                String str4 = j + "|" + mj7.e1().getInt("videoCaptionsEpoch", 0) + "|";
                if (str3 == null || !str3.startsWith(str4)) {
                    str = null;
                    vhb vhbVar2 = new vhb(thbVar2, f3cVar, str, new fg(i, j, bb7Var), new flc(this, vhbVarArr, (byte) 13));
                    this.b = vhbVar2;
                    vhbVarArr[0] = vhbVar2;
                    vhbVar2.d = 1;
                    if (a(bb7Var, j)) {
                        am7 a0 = am7.a0(i);
                        long B0 = bb7.B0(bb7Var.k);
                        int f1 = bb7Var.f1();
                        vhb vhbVar3 = this.b;
                        wpc wpcVar = new wpc(a0, B0, f1, j);
                        vhbVar3.p = wpcVar;
                        vhbVar3.r = false;
                        a0.a.b(new me2(a0, B0, f1, j, new xec((Object) vhbVar3, (Object) wpcVar, SystemClock.elapsedRealtime(), (byte) 9)));
                    }
                } else {
                    str2 = str3.substring(str4.length());
                }
            }
            str = str2;
            vhb vhbVar22 = new vhb(thbVar2, f3cVar, str, new fg(i, j, bb7Var), new flc(this, vhbVarArr, (byte) 13));
            this.b = vhbVar22;
            vhbVarArr[0] = vhbVar22;
            vhbVar22.d = 1;
            if (a(bb7Var, j)) {
            }
        }
        lj8Var.a();
    }

    public final void c() {
        vhb vhbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (vhbVar = this.b) == null || vhbVar.f == null) {
            return;
        }
        this.d = true;
        d68 d68Var = this.f;
        if (d68Var == null) {
            d68 d68Var2 = new d68(photoViewer.f0.getContext(), (byte) 1);
            this.f = d68Var2;
            d68Var2.setEnabled(false);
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
            ul8 ul8Var = photoViewer.f0;
            d68 d68Var3 = this.f;
            em8 em8Var = photoViewer.i3;
            ul8Var.addView(d68Var3, em8Var != null ? ul8Var.indexOfChild(em8Var) : -1, j3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (d68Var.getParent() == null) {
            ul8 ul8Var2 = photoViewer.f0;
            d68 d68Var4 = this.f;
            em8 em8Var2 = photoViewer.i3;
            ul8Var2.addView(d68Var4, em8Var2 != null ? ul8Var2.indexOfChild(em8Var2) : -1, j3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        vhb vhbVar2 = this.b;
        this.j = 0.0f;
        f();
        Context context = this.f.getContext();
        ul8 ul8Var3 = photoViewer.f0;
        ayb aybVar = photoViewer.w2;
        lp3 lp3Var = vhbVar2.f;
        ud1 ud1Var = new ud1(context, ul8Var3, aybVar, lp3Var == null ? "" : zp3.t(lp3Var.s()), new flc(this, vhbVar2, (byte) 14));
        this.e = ud1Var;
        vhbVar2.q(0L, 0L, new cn9(this, ud1Var, vhbVar2, (byte) 16));
        d68 d68Var5 = this.f;
        bua buaVar = this.k;
        d68Var5.removeCallbacks(buaVar);
        this.f.postOnAnimation(buaVar);
    }

    public final void d() {
        vhb vhbVar = this.b;
        if (vhbVar != null) {
            vhbVar.r();
        }
        ud1 ud1Var = this.e;
        if (ud1Var != null) {
            ud1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        d68 d68Var = this.f;
        if (d68Var != null) {
            d68Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void e() {
        vhb vhbVar = this.b;
        if (vhbVar == null || vhbVar.f == null) {
            return;
        }
        if (this.d) {
            mj7.e1().edit().putBoolean("asr_video_captions", false).apply();
            d();
        } else {
            mj7.e1().edit().putBoolean("asr_video_captions", true).apply();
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
        vhb vhbVar = this.b;
        if (vhbVar != null) {
            vhbVar.p(new rd1(textPaint, (byte) 1), min * 0.96f, 2);
        }
    }
}
