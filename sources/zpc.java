// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zpc {
    public final nj8 a;
    public xhb b;
    public String c;
    public boolean d;
    public ud1 e;
    public f68 f;
    public ArrayList g;
    public uhb h;
    public boolean i;
    public float j;
    public final dua k = new dua(this, (byte) 12);

    public zpc(nj8 nj8Var) {
        this.a = nj8Var;
    }

    public static boolean a(db7 db7Var, long j) {
        return (db7Var == null || db7Var.k == null || j == 0 || db7Var.f1() <= 0 || db7Var.r1) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, vhb vhbVar, db7 db7Var) {
        String str;
        String str2 = null;
        vhb vhbVar2 = (vhbVar == null || DictationAsr.K(i)) ? vhbVar : null;
        String c = vhbVar2 == null ? null : vhbVar2.c();
        if (TextUtils.equals(c, this.c)) {
            return;
        }
        d();
        xhb xhbVar = this.b;
        if (xhbVar != null) {
            xhbVar.f();
            this.b = null;
        }
        this.c = c;
        nj8 nj8Var = this.a;
        if (vhbVar2 != null) {
            xhb[] xhbVarArr = new xhb[1];
            long j = (db7Var == null || db7Var.F0() == null) ? 0L : db7Var.F0().id;
            h3c h3cVar = new h3c(nj8Var, (byte) 11);
            if (a(db7Var, j)) {
                String str3 = db7Var.k.videoSpeechLanguage;
                String str4 = j + "|" + oj7.e1().getInt("videoCaptionsEpoch", 0) + "|";
                if (str3 == null || !str3.startsWith(str4)) {
                    str = null;
                    xhb xhbVar2 = new xhb(vhbVar2, h3cVar, str, new fg(i, j, db7Var), new hlc(this, xhbVarArr, (byte) 13));
                    this.b = xhbVar2;
                    xhbVarArr[0] = xhbVar2;
                    xhbVar2.d = 1;
                    if (a(db7Var, j)) {
                        cm7 a0 = cm7.a0(i);
                        long B0 = db7.B0(db7Var.k);
                        int f1 = db7Var.f1();
                        xhb xhbVar3 = this.b;
                        ypc ypcVar = new ypc(a0, B0, f1, j);
                        xhbVar3.p = ypcVar;
                        xhbVar3.r = false;
                        a0.a.b(new me2(a0, B0, f1, j, new zec((Object) xhbVar3, (Object) ypcVar, SystemClock.elapsedRealtime(), (byte) 9)));
                    }
                } else {
                    str2 = str3.substring(str4.length());
                }
            }
            str = str2;
            xhb xhbVar22 = new xhb(vhbVar2, h3cVar, str, new fg(i, j, db7Var), new hlc(this, xhbVarArr, (byte) 13));
            this.b = xhbVar22;
            xhbVarArr[0] = xhbVar22;
            xhbVar22.d = 1;
            if (a(db7Var, j)) {
            }
        }
        nj8Var.a();
    }

    public final void c() {
        xhb xhbVar;
        PhotoViewer photoViewer = this.a.a;
        if (this.d || (xhbVar = this.b) == null || xhbVar.f == null) {
            return;
        }
        this.d = true;
        f68 f68Var = this.f;
        if (f68Var == null) {
            f68 f68Var2 = new f68(photoViewer.f0.getContext(), (byte) 1);
            this.f = f68Var2;
            f68Var2.setEnabled(false);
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
            wl8 wl8Var = photoViewer.f0;
            f68 f68Var3 = this.f;
            gm8 gm8Var = photoViewer.i3;
            wl8Var.addView(f68Var3, gm8Var != null ? wl8Var.indexOfChild(gm8Var) : -1, l3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        } else if (f68Var.getParent() == null) {
            wl8 wl8Var2 = photoViewer.f0;
            f68 f68Var4 = this.f;
            gm8 gm8Var2 = photoViewer.i3;
            wl8Var2.addView(f68Var4, gm8Var2 != null ? wl8Var2.indexOfChild(gm8Var2) : -1, l3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
        }
        xhb xhbVar2 = this.b;
        this.j = 0.0f;
        f();
        Context context = this.f.getContext();
        wl8 wl8Var3 = photoViewer.f0;
        cyb cybVar = photoViewer.w2;
        lp3 lp3Var = xhbVar2.f;
        ud1 ud1Var = new ud1(context, wl8Var3, cybVar, lp3Var == null ? "" : zp3.t(lp3Var.s()), new hlc(this, xhbVar2, (byte) 14));
        this.e = ud1Var;
        xhbVar2.q(0L, 0L, new en9(this, ud1Var, xhbVar2, (byte) 16));
        f68 f68Var5 = this.f;
        dua duaVar = this.k;
        f68Var5.removeCallbacks(duaVar);
        this.f.postOnAnimation(duaVar);
    }

    public final void d() {
        xhb xhbVar = this.b;
        if (xhbVar != null) {
            xhbVar.r();
        }
        ud1 ud1Var = this.e;
        if (ud1Var != null) {
            ud1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        f68 f68Var = this.f;
        if (f68Var != null) {
            f68Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void e() {
        xhb xhbVar = this.b;
        if (xhbVar == null || xhbVar.f == null) {
            return;
        }
        if (this.d) {
            oj7.e1().edit().putBoolean("asr_video_captions", false).apply();
            d();
        } else {
            oj7.e1().edit().putBoolean("asr_video_captions", true).apply();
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
        xhb xhbVar = this.b;
        if (xhbVar != null) {
            xhbVar.p(new rd1(textPaint, (byte) 1), min * 0.96f, 2);
        }
    }
}
