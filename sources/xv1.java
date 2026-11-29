// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.io.File;
import java.lang.ref.WeakReference;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xv1 implements wqb, p77 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final /* synthetic */ zv1 G;
    public SparseIntArray e;
    public j04 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public Bitmap j;
    public Bitmap k;
    public Canvas m;
    public BitmapShader n;
    public BitmapShader o;
    public boolean p;
    public AnimatorSet r;
    public boolean s;
    public s57 t;
    public s57 u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final Matrix c = new Matrix();
    public SparseIntArray d = new SparseIntArray();
    public final Paint l = new Paint();
    public final Rect E = new Rect();
    public final Rect F = new Rect();
    public boolean q = brb.I.o();

    public xv1(zv1 zv1Var) {
        int i;
        int i2;
        fsb fsbVar;
        this.G = zv1Var;
        if (p(false)) {
            i = ((e) zv1Var).currentAccount;
            gg2 e = gg2.e(i);
            long j = zv1Var.l6;
            LongSparseArray longSparseArray = e.h;
            fsb fsbVar2 = (fsb) longSparseArray.get(j);
            if (fsbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        fsbVar = new fsb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        fsbVar = new fsb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        fsbVar = new fsb(string, null);
                    }
                    fsbVar2 = fsbVar;
                    longSparseArray.put(j, fsbVar2);
                }
                fsbVar2 = null;
                longSparseArray.put(j, fsbVar2);
            }
            this.f = e.g(fsbVar2);
            i2 = ((e) zv1Var).currentAccount;
            TLRPC.WallPaper c = gg2.e(i2).c(zv1Var.l6);
            this.g = c;
            j04 j04Var = this.f;
            if (j04Var != null || c != null) {
                r(j04Var, c, false);
                hm.c3(new kd((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            brb.r1(true, true);
            return;
        }
        hm.c3(new kd((byte) 18));
    }

    @Override // wqb
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? brb.I.o() : this.q;
    }

    @Override // wqb
    public final void b(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h == null || (bitmap = this.j) == null || (bitmapShader = this.n) == null) {
            brb.q(f, f2, i, i2);
            return;
        }
        boolean z = this.p;
        Matrix matrix = this.c;
        if (z) {
            brb.r(this.k, this.o, matrix, i, i2, f, f2);
        } else {
            brb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
        }
    }

    @Override // wqb
    public final ColorFilter c() {
        return brb.v3;
    }

    @Override // wqb
    public final Paint d(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override // wqb
    public final boolean e() {
        return this.G.U7();
    }

    @Override // wqb
    public final int f(int i) {
        return h(i);
    }

    @Override // wqb
    public final boolean g() {
        return (this.h != null || this.s) ? this.n != null : brb.b1();
    }

    @Override // wqb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // wqb
    public final int h(int i) {
        int indexOfKey;
        Integer y0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (y0 = brb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return brb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = brb.im.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? brb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // wqb
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // wqb
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return brb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? brb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : brb.s0();
    }

    public final void m() {
        Drawable s57Var;
        for (Map.Entry entry : brb.dm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    s57Var = new s57(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    s57Var = new s57(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    s57Var = new s57(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    s57Var = new s57(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    s57Var = new s57(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    s57Var = new s57(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    s57Var = new s57(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    s57Var = new s57(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    s57Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (s57Var != null) {
                        int intValue = ((Integer) brb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            brb.A1(h(intValue), s57Var);
                            break;
                        }
                    }
                    break;
            }
            if (s57Var != null) {
                this.a.put((String) entry.getKey(), s57Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : brb.fm.entrySet()) {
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
            int intValue = ((Integer) brb.gm.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(h(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0307  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(Drawable drawable) {
        float f;
        boolean z;
        float f2;
        Paint d;
        Paint d2;
        int width;
        int i;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        Drawable drawable2 = drawable;
        zv1 zv1Var = this.G;
        if (zv1Var.Aa != null) {
            return;
        }
        int i2 = hm.q(drawable2)[0];
        int k = k(brb.cd, false);
        int i3 = brb.yd;
        int k2 = k(i3, false);
        if (k != 0 && this.g == null) {
            i2 = k;
        }
        boolean U7 = zv1Var.U7();
        if (U7) {
            i2 = co2.l(k(brb.Ea, false), k(brb.ua, false));
        }
        this.B = i2;
        if (drawable2 instanceof j92) {
            j92 j92Var = (j92) drawable2;
            f = j92Var.f == null ? j92Var.d : 0.0f;
            drawable2 = j92Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !U7 && ((drawable2 instanceof lj7) || (drawable2 instanceof BitmapDrawable)) && rha.o() != 0;
        this.C = z2;
        j04 j04Var = this.f;
        if (j04Var != null) {
            TLRPC.ChatTheme chatTheme = j04Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    if (tL_starGiftUnique != null && this.q) {
                        z = true;
                        this.D = z2;
                        if (z2) {
                            boolean z3 = drawable2 instanceof BitmapDrawable;
                            Rect rect = this.F;
                            f2 = 0.0f;
                            Rect rect2 = this.E;
                            if (z3) {
                                Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                if (bitmap.getWidth() > bitmap.getHeight()) {
                                    i = (int) (bitmap.getHeight() * (40.0f / bitmap.getWidth()));
                                    width = 40;
                                } else {
                                    width = (int) (bitmap.getWidth() * (40.0f / bitmap.getHeight()));
                                    i = 40;
                                }
                                this.j = Bitmap.createBitmap(width, i, Bitmap.Config.ARGB_8888);
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(bitmap, rect2, rect, (Paint) null);
                                Utilities.blurBitmap(this.j, 3);
                                this.m.drawColor(co2.p(-16777216, (int) (f * 255.0f)));
                                Bitmap bitmap2 = this.j;
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                this.n = new BitmapShader(bitmap2, tileMode, tileMode);
                                this.k = Bitmap.createBitmap(this.j);
                                this.o = new BitmapShader(this.k, tileMode, tileMode);
                                if (Build.VERSION.SDK_INT >= 33) {
                                    this.n.setFilterMode(2);
                                    this.o.setFilterMode(2);
                                }
                                this.p = true;
                            } else {
                                this.j = Bitmap.createBitmap(60, 80, Bitmap.Config.ARGB_8888);
                                Bitmap bitmap3 = ((lj7) drawable2).k;
                                this.k = bitmap3;
                                if (z) {
                                    this.k = Bitmap.createBitmap(bitmap3);
                                    new Canvas(this.k).drawColor(-870178270);
                                }
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                                this.m.drawColor(co2.p(-16777216, (int) (f * 255.0f)));
                                if (z) {
                                    this.m.drawColor(-870178270);
                                }
                                Bitmap bitmap4 = this.j;
                                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                                this.n = new BitmapShader(bitmap4, tileMode2, tileMode2);
                                this.o = new BitmapShader(this.k, tileMode2, tileMode2);
                                if (Build.VERSION.SDK_INT >= 33) {
                                    this.n.setFilterMode(2);
                                    this.o.setFilterMode(2);
                                }
                                this.p = true;
                            }
                        } else {
                            f2 = 0.0f;
                            this.j = null;
                            this.n = null;
                            this.k = null;
                            this.m = null;
                            this.p = false;
                        }
                        d = d("paintChatActionBackground");
                        Paint d3 = d("paintChatActionBackgroundSelected");
                        d2 = d("paintChatMessageBackgroundSelected");
                        HashMap hashMap = this.b;
                        if (d != null) {
                            Paint paint = (Paint) hashMap.get("paintChatActionBackgroundDarken");
                            if (paint == null) {
                                paint = new Paint(1);
                                hashMap.put("paintChatActionBackgroundDarken", paint);
                                paint.setColor(0);
                            }
                            if (this.C) {
                                ColorMatrix colorMatrix = new ColorMatrix();
                                if (drawable2 instanceof lj7) {
                                    if (((lj7) drawable2).q >= f2) {
                                        colorMatrix.setSaturation(1.6f);
                                        hm.l2(colorMatrix, this.q ? 0.97f : 0.92f);
                                        hm.h(colorMatrix, this.q ? 0.12f : -0.06f);
                                    } else {
                                        colorMatrix.setSaturation(1.1f);
                                        hm.l2(colorMatrix, this.q ? 0.4f : 0.8f);
                                        hm.h(colorMatrix, this.q ? 0.08f : -0.06f);
                                    }
                                } else {
                                    colorMatrix.setSaturation(1.6f);
                                    hm.l2(colorMatrix, this.q ? 0.9f : 0.84f);
                                    hm.h(colorMatrix, this.q ? 0.04f : 0.06f);
                                }
                                d.setAlpha(op7.d4);
                                d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                d.setShader(this.o);
                                d.setFilterBitmap(true);
                                d3.setAlpha(op7.d4);
                                ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                                hm.i(colorMatrix2, 0.26f);
                                hm.l2(colorMatrix2, 0.92f);
                                d3.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                                d3.setShader(this.o);
                                d3.setFilterBitmap(true);
                                paint.setAlpha(0);
                            } else {
                                d.setColorFilter(null);
                                d.setShader(null);
                                d3.setColorFilter(null);
                                d3.setShader(null);
                                paint.setAlpha(21);
                            }
                        }
                        if (d2 == null) {
                            d2 = new Paint(1);
                            hashMap.put("paintChatMessageBackgroundSelected", d2);
                        }
                        if (!this.D) {
                            if (k2 == 0) {
                                k2 = h(i3);
                            }
                            d2.setColor(k2);
                            d2.setColorFilter(null);
                            d2.setShader(null);
                            return;
                        }
                        ColorMatrix colorMatrix3 = new ColorMatrix();
                        hm.i(colorMatrix3, 2.5f);
                        hm.l2(colorMatrix3, 0.75f);
                        d2.setAlpha(64);
                        d2.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                        d2.setShader(this.o);
                        d2.setFilterBitmap(true);
                        return;
                    }
                }
            }
            tL_starGiftUnique = null;
            if (tL_starGiftUnique != null) {
                z = true;
                this.D = z2;
                if (z2) {
                }
                d = d("paintChatActionBackground");
                Paint d32 = d("paintChatActionBackgroundSelected");
                d2 = d("paintChatMessageBackgroundSelected");
                HashMap hashMap2 = this.b;
                if (d != null) {
                }
                if (d2 == null) {
                }
                if (!this.D) {
                }
            }
        }
        z = false;
        this.D = z2;
        if (z2) {
        }
        d = d("paintChatActionBackground");
        Paint d322 = d("paintChatActionBackgroundSelected");
        d2 = d("paintChatMessageBackgroundSelected");
        HashMap hashMap22 = this.b;
        if (d != null) {
        }
        if (d2 == null) {
        }
        if (!this.D) {
        }
    }

    public final boolean p(boolean z) {
        TLRPC.User user;
        zv1 zv1Var = this.G;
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
    
        if (android.text.TextUtils.equals(gg2.h(r15), gg2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(j04 j04Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        qm5 qm5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        qm5 qm5Var2;
        boolean equals;
        zv1 zv1Var = this.G;
        qm5Var = ((e) zv1Var).parentLayout;
        if (qm5Var == null || zv1Var.Aa != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.q;
        fsb fsbVar = j04Var != null ? j04Var.c : null;
        j04 j04Var2 = this.f;
        fsb fsbVar2 = j04Var2 != null ? j04Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!p(false)) {
                return;
            }
            if (fsb.a(fsbVar2, fsbVar) && this.q == booleanValue) {
                aq3 aq3Var = gg2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(j92.e(wallPaper.settings), j92.e(wallPaper2.settings))) {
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
        this.q = booleanValue;
        arb B0 = booleanValue ? brb.J : brb.B0();
        pm5 pm5Var = new pm5(B0, B0.Z, B0.o(), !z);
        j04 j04Var3 = this.f;
        if (j04Var3 == null && this.g == null) {
            Drawable s0 = brb.s0();
            this.C = s0 instanceof lj7;
            o(s0);
            this.v = this.C ? -1 : brb.w0(null, brb.Zc, false);
            this.w = this.C ? -1 : brb.w0(null, brb.ad, false);
            this.x = this.C ? -1 : brb.w0(null, brb.ad, false);
            this.y = this.C ? -1 : brb.w0(null, brb.bd, false);
        } else {
            if (this.C) {
                Drawable drawable = this.h;
                if (drawable instanceof lj7) {
                    Bitmap bitmap = ((lj7) drawable).k;
                    this.A = bitmap;
                    if (j04Var3 != null) {
                        TLRPC.ChatTheme chatTheme = j04Var3.d;
                        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                            TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                if (tL_starGiftUnique != null && this.q) {
                                    this.A = Bitmap.createBitmap(bitmap);
                                    new Canvas(this.A).drawColor(-870178270);
                                }
                            }
                        }
                        tL_starGiftUnique = null;
                        if (tL_starGiftUnique != null) {
                            this.A = Bitmap.createBitmap(bitmap);
                            new Canvas(this.A).drawColor(-870178270);
                        }
                    }
                }
            }
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                o(drawable2);
            }
        }
        this.z = this.B;
        this.v = this.C ? -1 : k(brb.Zc, true);
        this.w = this.C ? -1 : k(brb.ad, true);
        this.x = this.C ? -1 : k(brb.ad, true);
        this.y = this.C ? -1 : k(brb.bd, true);
        if (j04Var != null || wallPaper != null) {
            int i = hm.q(this.h)[0];
            m();
            n();
        }
        pm5Var.f = false;
        if (zv1Var.l6 < 0) {
            pm5Var.g = false;
        }
        pm5Var.h = new lh((Object) this, (Object) j04Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            pm5Var.k = new uv1(this);
            pm5Var.i = new rv1(this, b2);
            pm5Var.j = new rv1(this, b);
        } else {
            if (zv1Var.m1 != null) {
                zv1Var.Mc();
            }
            pm5Var.h.run();
        }
        pm5Var.e = true;
        pm5Var.m = this;
        pm5Var.l = (short) 250;
        qm5Var2 = ((e) zv1Var).parentLayout;
        ((ActionBarLayout) qm5Var2).e(pm5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(j04 j04Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        zqb zqbVar;
        SparseIntArray R0;
        int indexOfKey2;
        arb arbVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        arb O0;
        int i4;
        arb O02;
        j04 j04Var2 = j04Var;
        zv1 zv1Var = this.G;
        if (zv1Var.Aa != null) {
            return;
        }
        this.f = j04Var2;
        this.g = wallPaper;
        Drawable backgroundImage = zv1Var.fragmentView != null ? zv1Var.m1.getBackgroundImage() : null;
        lj7 lj7Var = backgroundImage instanceof lj7 ? (lj7) backgroundImage : null;
        int i5 = lj7Var != null ? lj7Var.i : 0;
        if ((j04Var2 == null || j04Var2.a) && wallPaper == null && (indexOfKey = brb.lm.indexOfKey(brb.cd)) >= 0) {
            brb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (j04Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = brb.s0();
            if (s0 instanceof lj7) {
                ((lj7) s0).t(i5);
            }
            this.h = null;
            if (brb.I.o() == this.q) {
                O02 = brb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (brb.O0(string) != null && !brb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (brb.O0(string2) != null && brb.O0(string2).o()) {
                    str = string2;
                }
                O02 = this.q ? brb.O0(str) : brb.O0(str2);
            }
            brb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            brb.J(a.b, false);
        }
        if (j04Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = j04Var2.f;
            arb i6 = j04Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((i04) j04Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                i04 i04Var = (i04) ((bn5) j04Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = i04Var.b(i7);
                TLRPC.TL_theme tL_theme = ((i04) j04Var2.f.get(z3 ? 1 : 0)).b;
                arb arbVar2 = new arb(brb.O0(brb.q0(b)));
                arrayList = arrayList2;
                zqbVar = arbVar2.c(i04Var.a(), b, tL_theme, i, true);
                arbVar2.u(zqbVar.a);
                i6 = arbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                zqbVar = sparseArray != null ? (zqb) sparseArray.get(((i04) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                R0 = brb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                R0 = str3 != null ? brb.R0(null, str3, strArr) : new SparseIntArray();
            }
            ((i04) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (zqbVar != null) {
                SparseIntArray clone = R0.clone();
                zqbVar.d(R0, clone);
                fsb fsbVar = j04Var2.c;
                if (fsbVar != null && !TextUtils.isEmpty(fsbVar.b) && (arbVar = zqbVar.b) != null && arbVar.b == null && !arbVar.o()) {
                    zqb.g(clone);
                }
                R0 = clone;
            }
            SparseIntArray sparseIntArray = brb.im;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (R0.indexOfKey(keyAt) < 0 && (indexOfKey2 = R0.indexOfKey(valueAt)) >= 0) {
                    R0.put(keyAt, R0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = brb.hm;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (R0.indexOfKey(i9) < 0) {
                    R0.put(i9, iArr[i9]);
                }
            }
            this.d = R0;
        }
        if (!TextUtils.isEmpty(gg2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.G).currentAccount;
            this.h = ap8.e(drawable2, i4, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = j92.d(this.h, wallPaper, this.q);
        } else {
            if (j04Var2.a) {
                arb d = j04.d(this.q);
                i3 = ((e) this.G).currentAccount;
                brb.I(d, j04Var2.g(i3, this.q ? 1 : 0), ((i04) j04Var2.f.get(this.q ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int h = h(brb.Ee);
                int h2 = h(brb.Fe);
                int h3 = h(brb.Ge);
                int h4 = h(brb.He);
                lj7 lj7Var2 = new lj7();
                lj7Var2.r(j04Var2.j(this.q ? 1 : 0).settings.intensity, lj7Var2.u);
                TLRPC.Document e = j04Var2.e();
                if (lj7Var2.y == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    lj7Var2.y = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    WeakReference weakReference = lj7Var2.c;
                    if (weakReference != null) {
                        lj7Var2.y.p0((View) weakReference.get());
                    }
                    if (lj7Var2.T) {
                        lj7Var2.y.I();
                    }
                }
                lj7Var2.y.d0(ep5.b(e), "80_80", null, null, null, 0);
                lj7Var2.y.N(1);
                lj7Var2.y.M(1);
                lj7Var2.n(true, h, h2, h3, h4);
                lj7Var2.t(i5);
                int f = lj7Var2.f();
                boolean z4 = this.q;
                h11 h11Var = new h11((Object) this, (Object) lj7Var2, (byte) 19);
                i04 i04Var2 = (i04) j04Var2.f.get(z4 ? 1 : 0);
                if (i04Var2 == null || i04Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h5 = j04Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = i04Var2.c.gift;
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
                    ep5 b2 = ep5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new h12((Object) h11Var, h5, (byte) 4);
                    dp5.z().I(imageReceiver2, null);
                }
                j04Var2 = j04Var;
                j04Var2.n(this.q ? 1 : 0, new tv1(this, j04Var2, z2, lj7Var2, f));
                drawable = lj7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (lj7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new sv1(lj7Var, (byte) 0));
                ofFloat.addListener(new vv1(lj7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof lj7) {
                lj7 lj7Var3 = (lj7) drawable3;
                lj7Var3.q(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new sv1(lj7Var3, (byte) 1));
                ofFloat2.addListener(new wv1(lj7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (j04Var2 != null || this.G.l6 < 0) {
            c = 0;
        } else {
            if (brb.I.o() == this.q) {
                O0 = brb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (brb.O0(string3) != null && !brb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (brb.O0(string4) != null && brb.O0(string4).o()) {
                    str = string4;
                }
                O0 = this.q ? brb.O0(str) : brb.O0(str2);
            }
            c = 0;
            brb.t(O0, false, this.q);
        }
        int i13 = hm.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        zv1 zv1Var = this.G;
        if (zv1Var.Aa == null && this.f == null && this.g == null) {
            boolean z = zv1Var.U7() && !rha.D0;
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        brb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(brb.s0());
                t(1.0f);
            }
        }
    }

    public final void t(float f) {
        int k;
        int k2;
        int k3;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this.b.isEmpty()) {
            return;
        }
        Paint d = d("paintChatActionBackground");
        Paint d2 = d("paintChatActionBackgroundSelected");
        Paint d3 = d("paintChatMessageBackgroundSelected");
        int i = this.B;
        boolean U7 = this.G.U7();
        int i2 = -1;
        if (this.C) {
            k = -1;
        } else {
            k = k(U7 ? brb.Fa : brb.Zc, true);
        }
        if (this.C) {
            k2 = -1;
        } else {
            k2 = k(U7 ? brb.Fa : brb.ad, true);
        }
        if (this.C) {
            k3 = -1;
        } else {
            k3 = k(U7 ? brb.Ha : brb.ad, true);
        }
        if (!this.C) {
            i2 = k(U7 ? brb.Ga : brb.bd, true);
        }
        if (f != 1.0f) {
            i = co2.f(f, this.z, i);
            k = co2.f(f, this.v, k);
            k2 = co2.f(f, this.w, k2);
            k3 = co2.f(f, this.x, k3);
            i2 = co2.f(f, this.y, i2);
        }
        if (d != null && !this.C) {
            d.setColor(i);
            d2.setColor(i);
        }
        Paint d4 = d("paintChatActionText");
        if (d4 != null) {
            ((TextPaint) d4).linkColor = k2;
            d("paintChatActionText").setColor(k);
            d("paintChatBotButton").setColor(k3);
        }
        brb.A1(k, getDrawable("drawableMsgStickerCheck"));
        brb.A1(k, getDrawable("drawableMsgStickerClock"));
        brb.A1(k, getDrawable("drawableMsgStickerHalfCheck"));
        brb.A1(k, getDrawable("drawableMsgStickerPinned"));
        brb.A1(k, getDrawable("drawableMsgStickerReplies"));
        brb.A1(k, getDrawable("drawableMsgStickerViews"));
        brb.A1(i2, getDrawable("drawableBotInline"));
        brb.A1(i2, getDrawable("drawableBotLink"));
        brb.A1(i2, getDrawable("drawableBotLock"));
        brb.A1(i2, getDrawable("drawable_botInvite"));
        brb.A1(i2, getDrawable("drawableCommentSticker"));
        brb.A1(i2, getDrawable("drawableGoIcon"));
        brb.A1(i2, getDrawable("drawableReplyIcon"));
        brb.A1(i2, getDrawable("drawableShareIcon"));
        if (this.m == null || (bitmap = this.k) == null) {
            return;
        }
        Rect rect = this.F;
        Rect rect2 = this.E;
        if (f == 1.0f || (bitmap2 = this.A) == null) {
            this.p = true;
            rect2.set(0, 0, bitmap.getWidth(), this.k.getHeight());
            rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
            this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
            if (d != null) {
                d.setShader(this.o);
                d2.setShader(this.o);
            }
            if (d3 != null) {
                d3.setShader(this.o);
                return;
            }
            return;
        }
        this.p = false;
        rect2.set(0, 0, bitmap2.getWidth(), this.A.getHeight());
        rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
        this.m.drawBitmap(this.A, rect2, rect, (Paint) null);
        Paint paint = this.l;
        paint.setAlpha((int) (f * 255.0f));
        rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
        rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
        this.m.drawBitmap(this.k, rect2, rect, paint);
        if (d != null) {
            d.setShader(this.n);
            d2.setShader(this.n);
        }
        if (d3 != null) {
            d3.setShader(this.n);
        }
    }
}
