// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xv1 implements k0c, dd7 {
    public SparseIntArray e;
    public e24 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public eb7 m;
    public eb7 n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Bitmap t;
    public int u;
    public boolean v;
    public boolean w;
    public final /* synthetic */ zv1 z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final uja c = new uja();
    public SparseIntArray d = new SparseIntArray();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public boolean j = p0c.I.o();

    public xv1(zv1 zv1Var) {
        int i;
        int i2;
        w1c w1cVar;
        this.z = zv1Var;
        if (p(false)) {
            i = ((e) zv1Var).currentAccount;
            hh2 e = hh2.e(i);
            long j = zv1Var.m6;
            LongSparseArray longSparseArray = e.h;
            w1c w1cVar2 = (w1c) longSparseArray.get(j);
            if (w1cVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        w1cVar = new w1c(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        w1cVar = new w1c(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        w1cVar = new w1c(string, null);
                    }
                    w1cVar2 = w1cVar;
                    longSparseArray.put(j, w1cVar2);
                }
                w1cVar2 = null;
                longSparseArray.put(j, w1cVar2);
            }
            this.f = e.g(w1cVar2);
            i2 = ((e) zv1Var).currentAccount;
            TLRPC.WallPaper c = hh2.e(i2).c(zv1Var.m6);
            this.g = c;
            e24 e24Var = this.f;
            if (e24Var != null || c != null) {
                r(e24Var, c, false);
                bm.g3(new vc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            p0c.r1(true, true);
            return;
        }
        bm.g3(new vc((byte) 18));
    }

    @Override // k0c
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? p0c.I.o() : this.j;
    }

    @Override // k0c
    public final ColorFilter b() {
        return p0c.p3;
    }

    @Override // k0c
    public final Paint c(String str) {
        if (this.f == null && this.h == null && !this.l) {
            return null;
        }
        int i = p0c.a;
        int i2 = 0;
        if (str != null) {
            switch (str) {
                case "paintChatMessageBackgroundSelected":
                    i2 = 3;
                    break;
                case "paintChatActionBackground":
                    i2 = 1;
                    break;
                case "paintChatActionBackgroundSelected":
                    i2 = 2;
                    break;
            }
        }
        return i2 != 0 ? this.c.c(i2) : (Paint) this.b.get(str);
    }

    @Override // k0c
    public final uja d() {
        return (this.f == null && this.h == null && !this.l) ? p0c.X : this.c;
    }

    @Override // k0c
    public final boolean e() {
        return this.z.R7();
    }

    @Override // k0c
    public final int f(int i) {
        return h(i);
    }

    @Override // k0c
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : p0c.X.e();
    }

    @Override // k0c
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // k0c
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = p0c.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return p0c.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = p0c.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? p0c.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // k0c
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // k0c
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return p0c.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? p0c.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : p0c.r0();
    }

    public final void m() {
        Drawable eb7Var;
        for (Map.Entry entry : p0c.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    eb7Var = new eb7(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    eb7Var = new eb7(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    eb7Var = new eb7(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    eb7Var = new eb7(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    eb7Var = new eb7(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    eb7Var = new eb7(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    eb7Var = new eb7(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    eb7Var = new eb7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    eb7Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (eb7Var != null) {
                        int intValue = ((Integer) p0c.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            p0c.A1(h(intValue), eb7Var);
                            break;
                        }
                    }
                    break;
            }
            if (eb7Var != null) {
                this.a.put((String) entry.getKey(), eb7Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : p0c.Xl.entrySet()) {
            Paint paint2 = (Paint) entry.getValue();
            if (paint2 instanceof TextPaint) {
                paint = new TextPaint();
                paint.setTextSize(paint2.getTextSize());
                paint.setTypeface(paint2.getTypeface());
            } else {
                paint = new Paint();
            }
            if ((paint2.getFlags() & 1) != 0) {
                paint.setFlags(1);
            }
            int intValue = ((Integer) p0c.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(h(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(Drawable drawable) {
        float f;
        boolean z;
        float f2;
        wh8 wh8Var;
        Bitmap bitmap;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        Drawable drawable2 = drawable;
        zv1 zv1Var = this.z;
        if (zv1Var.Ga != null) {
            return;
        }
        int i3 = bm.q(drawable2)[0];
        int k = k(p0c.Wc, false);
        int i4 = p0c.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean R7 = zv1Var.R7();
        if (R7) {
            i3 = fp2.l(k(p0c.ya, false), k(p0c.oa, false));
        }
        this.u = i3;
        if (drawable2 instanceof aa2) {
            aa2 aa2Var = (aa2) drawable2;
            f = aa2Var.f == null ? aa2Var.d : 0.0f;
            drawable2 = aa2Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !R7 && ((drawable2 instanceof cp7) || (drawable2 instanceof BitmapDrawable));
        this.v = z2;
        e24 e24Var = this.f;
        if (e24Var != null) {
            TLRPC.ChatTheme chatTheme = e24Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    if (tL_starGiftUnique != null && this.j) {
                        z = true;
                        this.w = z2;
                        if (!z2) {
                            f2 = 0.0f;
                            wh8Var = null;
                            bitmap = null;
                        } else if (drawable2 instanceof BitmapDrawable) {
                            Bitmap bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                            int i5 = 40;
                            if (bitmap2.getWidth() > bitmap2.getHeight()) {
                                i2 = (int) ((40.0f / bitmap2.getWidth()) * bitmap2.getHeight());
                            } else {
                                i5 = (int) ((40.0f / bitmap2.getHeight()) * bitmap2.getWidth());
                                i2 = 40;
                            }
                            bitmap = Bitmap.createBitmap(i5, i2, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmap);
                            f2 = 0.0f;
                            int width = bitmap2.getWidth();
                            int height = bitmap2.getHeight();
                            Rect rect = this.x;
                            rect.set(0, 0, width, height);
                            Rect rect2 = this.y;
                            rect2.set(0, 0, i5, i2);
                            canvas.drawBitmap(bitmap2, rect, rect2, (Paint) null);
                            Utilities.blurBitmap(bitmap, 3);
                            canvas.drawColor(fp2.p(-16777216, (int) (f * 255.0f)));
                            wh8Var = null;
                        } else {
                            f2 = 0.0f;
                            cp7 cp7Var = (cp7) drawable2;
                            bitmap = cp7Var.h;
                            int i6 = oya.T;
                            wh8Var = new wh8((Object) cp7Var, (byte) 19);
                            if (z) {
                                bitmap = Bitmap.createBitmap(bitmap);
                                new Canvas(bitmap).drawColor(-870178270);
                            }
                        }
                        uja ujaVar = this.c;
                        ujaVar.h(bitmap, wh8Var);
                        ujaVar.i(1).c.a(i3);
                        ujaVar.i(2).c.a(i3);
                        if (this.v) {
                            ColorMatrix colorMatrix = new ColorMatrix();
                            if (drawable2 instanceof cp7) {
                                if (((cp7) drawable2).s >= f2) {
                                    colorMatrix.setSaturation(1.6f);
                                    bm.p2(colorMatrix, this.j ? 0.97f : 0.92f);
                                    bm.h(colorMatrix, this.j ? 0.12f : -0.06f);
                                } else {
                                    colorMatrix.setSaturation(1.1f);
                                    bm.p2(colorMatrix, this.j ? 0.4f : 0.8f);
                                    bm.h(colorMatrix, this.j ? 0.08f : -0.06f);
                                }
                            } else {
                                colorMatrix.setSaturation(1.6f);
                                bm.p2(colorMatrix, this.j ? 0.9f : 0.84f);
                                bm.h(colorMatrix, this.j ? 0.04f : 0.06f);
                            }
                            ujaVar.f(1, colorMatrix, xw7.d4);
                            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                            bm.i(colorMatrix2, 0.26f);
                            bm.p2(colorMatrix2, 0.92f);
                            ujaVar.f(2, colorMatrix2, xw7.d4);
                        } else {
                            ujaVar.f(1, null, xw7.d4);
                            ujaVar.f(2, null, xw7.d4);
                        }
                        if (this.w) {
                            ColorMatrix colorMatrix3 = new ColorMatrix();
                            bm.i(colorMatrix3, 2.5f);
                            bm.p2(colorMatrix3, 0.75f);
                            i = 3;
                            ujaVar.f(3, colorMatrix3, 64);
                        } else {
                            i = 3;
                            ujaVar.f(3, null, xw7.d4);
                        }
                        if (k2 == 0) {
                            k2 = h(i4);
                        }
                        ujaVar.i(i).c.a(k2);
                    }
                }
            }
            tL_starGiftUnique = null;
            if (tL_starGiftUnique != null) {
                z = true;
                this.w = z2;
                if (!z2) {
                }
                uja ujaVar2 = this.c;
                ujaVar2.h(bitmap, wh8Var);
                ujaVar2.i(1).c.a(i3);
                ujaVar2.i(2).c.a(i3);
                if (this.v) {
                }
                if (this.w) {
                }
                if (k2 == 0) {
                }
                ujaVar2.i(i).c.a(k2);
            }
        }
        z = false;
        this.w = z2;
        if (!z2) {
        }
        uja ujaVar22 = this.c;
        ujaVar22.h(bitmap, wh8Var);
        ujaVar22.i(1).c.a(i3);
        ujaVar22.i(2).c.a(i3);
        if (this.v) {
        }
        if (this.w) {
        }
        if (k2 == 0) {
        }
        ujaVar22.i(i).c.a(k2);
    }

    public final boolean p(boolean z) {
        TLRPC.User user;
        zv1 zv1Var = this.z;
        if (zv1Var.h != null) {
            return false;
        }
        if (z) {
            return (zv1Var.e != null || (user = zv1Var.f) == null || user.bot) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r8 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (android.text.TextUtils.equals(hh2.h(r15), hh2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(e24 e24Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        tr5 tr5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        tr5 tr5Var2;
        boolean equals;
        zv1 zv1Var = this.z;
        tr5Var = ((e) zv1Var).parentLayout;
        if (tr5Var == null || zv1Var.Ga != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        w1c w1cVar = e24Var != null ? e24Var.c : null;
        e24 e24Var2 = this.f;
        w1c w1cVar2 = e24Var2 != null ? e24Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!p(false)) {
                return;
            }
            if (w1c.a(w1cVar2, w1cVar) && this.j == booleanValue) {
                wr3 wr3Var = hh2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(aa2.e(wallPaper.settings), aa2.e(wallPaper2.settings))) {
                            }
                        }
                    }
                    equals = false;
                }
                if (equals) {
                    return;
                }
            }
        }
        this.j = booleanValue;
        o0c B0 = booleanValue ? p0c.J : p0c.B0();
        sr5 sr5Var = new sr5(B0, B0.Z, B0.o(), !z);
        e24 e24Var3 = this.f;
        if (e24Var3 == null && this.g == null) {
            Drawable r0 = p0c.r0();
            this.v = r0 instanceof cp7;
            o(r0);
            this.o = this.v ? -1 : p0c.v0(null, p0c.Tc, false);
            this.p = this.v ? -1 : p0c.v0(null, p0c.Uc, false);
            this.q = this.v ? -1 : p0c.v0(null, p0c.Uc, false);
            this.r = this.v ? -1 : p0c.v0(null, p0c.Vc, false);
        } else {
            if (this.v) {
                Drawable drawable = this.h;
                if (drawable instanceof cp7) {
                    Bitmap bitmap = ((cp7) drawable).h;
                    this.t = bitmap;
                    if (e24Var3 != null) {
                        TLRPC.ChatTheme chatTheme = e24Var3.d;
                        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                            TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                if (tL_starGiftUnique != null && this.j) {
                                    this.t = Bitmap.createBitmap(bitmap);
                                    new Canvas(this.t).drawColor(-870178270);
                                }
                            }
                        }
                        tL_starGiftUnique = null;
                        if (tL_starGiftUnique != null) {
                            this.t = Bitmap.createBitmap(bitmap);
                            new Canvas(this.t).drawColor(-870178270);
                        }
                    }
                }
            }
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                o(drawable2);
            }
        }
        this.s = this.u;
        this.o = this.v ? -1 : k(p0c.Tc, true);
        this.p = this.v ? -1 : k(p0c.Uc, true);
        this.q = this.v ? -1 : k(p0c.Uc, true);
        this.r = this.v ? -1 : k(p0c.Vc, true);
        if (e24Var != null || wallPaper != null) {
            int i = bm.q(this.h)[0];
            m();
            n();
        }
        sr5Var.f = false;
        if (zv1Var.m6 < 0) {
            sr5Var.g = false;
        }
        sr5Var.h = new fh((Object) this, (Object) e24Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            sr5Var.k = new uv1(this);
            sr5Var.i = new rv1(this, b2);
            sr5Var.j = new rv1(this, b);
        } else {
            if (zv1Var.n1 != null) {
                zv1Var.Oc();
            }
            sr5Var.h.run();
        }
        sr5Var.e = true;
        sr5Var.m = this;
        sr5Var.l = (short) 250;
        tr5Var2 = ((e) zv1Var).parentLayout;
        ((ActionBarLayout) tr5Var2).e(sr5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(e24 e24Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        n0c n0cVar;
        SparseIntArray S0;
        int indexOfKey2;
        o0c o0cVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        o0c P0;
        int i4;
        o0c P02;
        e24 e24Var2 = e24Var;
        zv1 zv1Var = this.z;
        if (zv1Var.Ga != null) {
            return;
        }
        this.f = e24Var2;
        this.g = wallPaper;
        Drawable backgroundImage = zv1Var.fragmentView != null ? zv1Var.n1.getBackgroundImage() : null;
        cp7 cp7Var = backgroundImage instanceof cp7 ? (cp7) backgroundImage : null;
        int i5 = cp7Var != null ? cp7Var.g : 0;
        if ((e24Var2 == null || e24Var2.a) && wallPaper == null && (indexOfKey = p0c.dm.indexOfKey(p0c.Wc)) >= 0) {
            p0c.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (e24Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = p0c.r0();
            if (r0 instanceof cp7) {
                ((cp7) r0).x(i5);
            }
            this.h = null;
            if (p0c.I.o() == this.j) {
                P02 = p0c.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (p0c.P0(string) != null && !p0c.P0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (p0c.P0(string2) != null && p0c.P0(string2).o()) {
                    str = string2;
                }
                P02 = this.j ? p0c.P0(str) : p0c.P0(str2);
            }
            p0c.q(P02, false, this.j);
            o(this.h);
            this.l = false;
            s();
            return;
        }
        this.l = false;
        if (a.b != null) {
            p0c.H(a.b, false);
        }
        if (e24Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.z).currentAccount;
            boolean z3 = this.j;
            ArrayList arrayList2 = e24Var2.f;
            o0c i6 = e24Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((d24) e24Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                d24 d24Var = (d24) ((es5) e24Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = d24Var.b(i7);
                TLRPC.TL_theme tL_theme = ((d24) e24Var2.f.get(z3 ? 1 : 0)).b;
                o0c o0cVar2 = new o0c(p0c.P0(p0c.p0(b)));
                arrayList = arrayList2;
                n0cVar = o0cVar2.c(d24Var.a(), b, tL_theme, i, true);
                o0cVar2.u(n0cVar.a);
                i6 = o0cVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                n0cVar = sparseArray != null ? (n0c) sparseArray.get(((d24) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                S0 = p0c.S0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                S0 = str3 != null ? p0c.S0(null, str3, strArr) : new SparseIntArray();
            }
            ((d24) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (n0cVar != null) {
                SparseIntArray clone = S0.clone();
                n0cVar.d(S0, clone);
                w1c w1cVar = e24Var2.c;
                if (w1cVar != null && !TextUtils.isEmpty(w1cVar.b) && (o0cVar = n0cVar.b) != null && o0cVar.b == null && !o0cVar.o()) {
                    n0c.g(clone);
                }
                S0 = clone;
            }
            SparseIntArray sparseIntArray = p0c.am;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (S0.indexOfKey(keyAt) < 0 && (indexOfKey2 = S0.indexOfKey(valueAt)) >= 0) {
                    S0.put(keyAt, S0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = p0c.Zl;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (S0.indexOfKey(i9) < 0) {
                    S0.put(i9, iArr[i9]);
                }
            }
            this.d = S0;
        }
        if (!TextUtils.isEmpty(hh2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.z).currentAccount;
            this.h = cx8.e(drawable2, i4, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = aa2.d(this.h, wallPaper, this.j);
        } else {
            if (e24Var2.a) {
                o0c d = e24.d(this.j);
                i3 = ((e) this.z).currentAccount;
                p0c.G(d, e24Var2.g(i3, this.j ? 1 : 0), ((d24) e24Var2.f.get(this.j ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int h = h(p0c.ye);
                int h2 = h(p0c.ze);
                int h3 = h(p0c.Ae);
                int h4 = h(p0c.Be);
                cp7 cp7Var2 = new cp7();
                cp7Var2.v(e24Var2.j(this.j ? 1 : 0).settings.intensity, cp7Var2.t);
                TLRPC.Document e = e24Var2.e();
                if (cp7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    cp7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    cp7Var2.L.n0(cp7Var2.M);
                    if (cp7Var2.N) {
                        cp7Var2.L.H();
                    }
                }
                cp7Var2.L.b0(gu5.b(e), "80_80", null, null, null, 0);
                cp7Var2.L.M(1);
                cp7Var2.L.L(1);
                cp7Var2.i();
                cp7Var2.q(true, h, h2, h3, h4);
                cp7Var2.x(i5);
                int f = cp7Var2.f();
                boolean z4 = this.j;
                n11 n11Var = new n11((Object) this, (Object) cp7Var2, (byte) 19);
                d24 d24Var2 = (d24) e24Var2.f.get(z4 ? 1 : 0);
                if (d24Var2 == null || d24Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h5 = e24Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = d24Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i10);
                            int i11 = i10 + 1;
                            int i12 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i12;
                                i10 = i11;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    gu5 b2 = gu5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.z1 = false;
                    imageReceiver2.b0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new f12((Object) n11Var, h5, (byte) 4);
                    fu5.z().J(imageReceiver2, null);
                }
                e24Var2 = e24Var;
                e24Var2.n(this.j ? 1 : 0, new tv1(this, e24Var2, z2, cp7Var2, f));
                drawable = cp7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (cp7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new sv1(cp7Var, (byte) 0));
                ofFloat.addListener(new vv1(cp7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof cp7) {
                cp7 cp7Var3 = (cp7) drawable3;
                cp7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new sv1(cp7Var3, (byte) 1));
                ofFloat2.addListener(new wv1(cp7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (e24Var2 != null || this.z.m6 < 0) {
            c = 0;
        } else {
            if (p0c.I.o() == this.j) {
                P0 = p0c.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (p0c.P0(string3) != null && !p0c.P0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (p0c.P0(string4) != null && p0c.P0(string4).o()) {
                    str = string4;
                }
                P0 = this.j ? p0c.P0(str) : p0c.P0(str2);
            }
            c = 0;
            p0c.q(P0, false, this.j);
        }
        int i13 = bm.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        zv1 zv1Var = this.z;
        if (zv1Var.Ga == null && this.f == null && this.g == null) {
            boolean z = zv1Var.R7() && !hqa.B0;
            if (z || this.l) {
                this.l = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        p0c.H(a.b, false);
                    }
                    m();
                    n();
                }
                o(p0c.r0());
                t(1.0f);
            }
        }
    }

    public final void t(float f) {
        int k;
        int k2;
        int k3;
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.u;
        boolean R7 = this.z.R7();
        int i2 = -1;
        if (this.v) {
            k = -1;
        } else {
            k = k(R7 ? p0c.za : p0c.Tc, true);
        }
        if (this.v) {
            k2 = -1;
        } else {
            k2 = k(R7 ? p0c.za : p0c.Uc, true);
        }
        if (this.v) {
            k3 = -1;
        } else {
            k3 = k(R7 ? p0c.Ba : p0c.Uc, true);
        }
        if (!this.v) {
            i2 = k(R7 ? p0c.Aa : p0c.Vc, true);
        }
        if (f != 1.0f) {
            i = fp2.f(f, this.s, i);
            k = fp2.f(f, this.o, k);
            k2 = fp2.f(f, this.p, k2);
            k3 = fp2.f(f, this.q, k3);
            i2 = fp2.f(f, this.r, i2);
        }
        boolean z = this.v;
        uja ujaVar = this.c;
        if (!z) {
            ujaVar.i(1).c.a(i);
            ujaVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = k2;
            c("paintChatActionText").setColor(k);
            c("paintChatBotButton").setColor(k3);
        }
        p0c.A1(k, getDrawable("drawableMsgStickerCheck"));
        p0c.A1(k, getDrawable("drawableMsgStickerClock"));
        p0c.A1(k, getDrawable("drawableMsgStickerHalfCheck"));
        p0c.A1(k, getDrawable("drawableMsgStickerPinned"));
        p0c.A1(k, getDrawable("drawableMsgStickerReplies"));
        p0c.A1(k, getDrawable("drawableMsgStickerViews"));
        p0c.A1(i2, getDrawable("drawableBotInline"));
        p0c.A1(i2, getDrawable("drawableBotLink"));
        p0c.A1(i2, getDrawable("drawableBotLock"));
        p0c.A1(i2, getDrawable("drawable_botInvite"));
        p0c.A1(i2, getDrawable("drawableCommentSticker"));
        p0c.A1(i2, getDrawable("drawableGoIcon"));
        p0c.A1(i2, getDrawable("drawableReplyIcon"));
        p0c.A1(i2, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.t : null;
        ujaVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (ujaVar.h == bitmap2 && (bitmap2 == null || ujaVar.i == f)) {
            return;
        }
        ujaVar.h = bitmap2;
        ujaVar.i = f;
        ujaVar.j++;
    }
}
