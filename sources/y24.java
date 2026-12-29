// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y24 {
    public static final int[] h = {yle.la, yle.lb, yle.xi, yle.ye, yle.ze, yle.Ae, yle.Be, yle.Ce};
    public boolean a;
    public boolean b;
    public fne c;
    public czb d;
    public String e;
    public final ArrayList f;
    public final int g;

    public y24(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new fne(str, null);
        this.d = b3i.a(str);
        x24 x24Var = new x24();
        x24Var.b = tL_theme;
        x24Var.d = 0;
        arrayList.add(x24Var);
        x24 x24Var2 = new x24();
        x24Var2.b = tL_theme;
        x24Var2.d = 1;
        arrayList.add(x24Var2);
    }

    public static y24 a(int i) {
        y24 y24Var = new y24(i);
        y24Var.e = "❌";
        y24Var.c = fne.d("❌");
        y24Var.d = b3i.a("❌");
        y24Var.b = true;
        x24 x24Var = new x24();
        x24Var.a = d(true);
        ArrayList arrayList = y24Var.f;
        arrayList.add(x24Var);
        x24 x24Var2 = new x24();
        x24Var2.a = d(false);
        arrayList.add(x24Var2);
        return y24Var;
    }

    public static y24 b(int i) {
        y24 y24Var = new y24(i);
        y24Var.e = "🏠";
        y24Var.c = fne.d("🏠");
        y24Var.d = b3i.a(y24Var.e);
        x24 x24Var = new x24();
        x24Var.a = yle.Q0("Blue");
        x24Var.e = 99;
        ArrayList arrayList = y24Var.f;
        arrayList.add(x24Var);
        x24 x24Var2 = new x24();
        x24Var2.a = yle.Q0("Day");
        x24Var2.e = 9;
        arrayList.add(x24Var2);
        x24 x24Var3 = new x24();
        x24Var3.a = yle.Q0("Night");
        x24Var3.e = 0;
        arrayList.add(x24Var3);
        x24 x24Var4 = new x24();
        x24Var4.a = yle.Q0("Dark Blue");
        x24Var4.e = 0;
        arrayList.add(x24Var4);
        return y24Var;
    }

    public static y24 c(int i, TLRPC.TL_theme tL_theme) {
        y24 y24Var = new y24(i);
        String str = tL_theme.emoticon;
        y24Var.e = str;
        y24Var.c = new fne(str, null);
        y24Var.d = b3i.a(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            x24 x24Var = new x24();
            x24Var.b = tL_theme;
            x24Var.d = i2;
            y24Var.f.add(x24Var);
        }
        return y24Var;
    }

    public static xle d(boolean z) {
        xle B0 = z ? yle.J : yle.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = yle.Q0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = yle.Q0(z ? "Dark Blue" : "Blue");
            }
        }
        return new xle(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return yle.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        return yle.D0(i);
    }

    public static void p(int i, long j, m4d m4dVar, ubf ubfVar) {
        if (m4dVar.pattern) {
            nm.h3(new nn3(i, wwf.b(m4dVar), !TextUtils.isEmpty(m4dVar.slug), m4dVar, new a82(ubfVar, (byte) 1)));
        } else {
            tg2.e(i);
            tg2.s.b(new tu(j, (Object) new hv0(i, j, m4dVar, ubfVar), (byte) 9));
        }
    }

    public static void r(xle xleVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        wle wleVar;
        if (xleVar != null) {
            if (i < 0 || (sparseArray = xleVar.e0) == null || !((wleVar = (wle) sparseArray.get(i)) == null || wleVar.z)) {
                if (xleVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (xleVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (xleVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (xleVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (xleVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, xleVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        czb czbVar = this.d;
        if (czbVar instanceof ezb) {
            return hre.e(((ezb) czbVar).gift);
        }
        if (czbVar instanceof dzb) {
            return zz6.e0(this.g).W(((dzb) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        wle wleVar;
        SparseIntArray T0;
        int indexOfKey;
        xle xleVar;
        wle wleVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((x24) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        xle j = j(i2);
        if (j == null) {
            int i3 = ((x24) arrayList.get(i2)).d;
            wr5 wr5Var = (wr5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((x24) arrayList.get(i2)).b;
            xle Q0 = wr5Var != null ? yle.Q0(yle.p0(((x24) wr5Var).b(i3))) : yle.Q0("Blue");
            if (Q0 != null) {
                xle xleVar2 = new xle(Q0);
                if (wr5Var != null) {
                    x24 x24Var = (x24) wr5Var;
                    wleVar2 = xleVar2.c(x24Var.a(), x24Var.b(i3), tL_theme, i, true);
                } else {
                    wleVar2 = null;
                }
                if (wleVar2 != null) {
                    xleVar2.u(wleVar2.a);
                }
                wleVar = wleVar2;
                j = xleVar2;
            }
            wleVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                wleVar = (wle) sparseArray.get(((x24) arrayList.get(i2)).e);
            }
            wleVar = null;
        }
        if (j == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            T0 = yle.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            T0 = str != null ? yle.T0(null, str, strArr) : new SparseIntArray();
        }
        int i4 = 0;
        ((x24) arrayList.get(i2)).g = strArr[0];
        if (wleVar != null) {
            SparseIntArray clone = T0.clone();
            wleVar.d(T0, clone);
            fne fneVar = this.c;
            if (fneVar != null && !TextUtils.isEmpty(fneVar.b) && (xleVar = wleVar.b) != null && xleVar.b == null && !xleVar.o()) {
                wle.g(clone);
            }
            T0 = clone;
        }
        SparseIntArray sparseIntArray2 = yle.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((x24) arrayList.get(i2)).f = sparseIntArray3;
        while (true) {
            try {
                int[] iArr = h;
                if (i4 >= iArr.length) {
                    return sparseIntArray3;
                }
                int i5 = iArr[i4];
                int indexOfKey2 = T0.indexOfKey(i5);
                if (indexOfKey2 >= 0) {
                    sparseIntArray3.put(i5, T0.valueAt(indexOfKey2));
                } else {
                    int i6 = sparseIntArray2.get(i5, -1);
                    if (i6 >= 0 && (indexOfKey = T0.indexOfKey(i6)) >= 0) {
                        sparseIntArray3.put(i5, T0.valueAt(indexOfKey));
                    }
                }
                i4++;
            } catch (Exception e) {
                ug4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final TL_stars.TL_starGiftUnique h() {
        czb czbVar = this.d;
        if (!(czbVar instanceof ezb)) {
            return null;
        }
        TL_stars.StarGift starGift = ((ezb) czbVar).gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) starGift;
        }
        return null;
    }

    public final long i(int i) {
        return ((x24) this.f.get(i)).a();
    }

    public final xle j(int i) {
        return ((x24) this.f.get(i)).a;
    }

    public final m4d k(int i) {
        x24 x24Var = (x24) this.f.get(i);
        avc b = x24Var.b(x24Var.d);
        if (b != null) {
            return b.wallpaper;
        }
        return null;
    }

    public final void l() {
        g(0, 0);
        g(0, 1);
    }

    public final boolean m() {
        return this.a || this.b;
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i2) != null) {
                SparseIntArray g = g(i, i2);
                ((x24) arrayList.get(i2)).h = f(g, yle.la);
                ((x24) arrayList.get(i2)).i = f(g, yle.lb);
                ((x24) arrayList.get(i2)).j = f(g, yle.xi);
                ((x24) arrayList.get(i2)).k = g.get(yle.ye, 0);
                ((x24) arrayList.get(i2)).l = g.get(yle.ze, 0);
                ((x24) arrayList.get(i2)).m = g.get(yle.Ae, 0);
                ((x24) arrayList.get(i2)).n = g.get(yle.Be, 0);
                x24 x24Var = (x24) arrayList.get(i2);
                g.get(yle.Ce, 0);
                x24Var.getClass();
                if (((x24) arrayList.get(i2)).a != null && ((x24) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((x24) arrayList.get(i2)).e >= 0 ? ((x24) arrayList.get(i2)).e : ((x24) arrayList.get(i2)).a.c0) == 99) {
                        ((x24) arrayList.get(i2)).k = -2368069;
                        ((x24) arrayList.get(i2)).l = -9722489;
                        ((x24) arrayList.get(i2)).m = -2762611;
                        ((x24) arrayList.get(i2)).n = -7817084;
                    }
                }
            }
            i2++;
        }
    }

    public final void o(int i, ResultCallback resultCallback) {
        m4d k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
            }
        } else {
            long i2 = i(i);
            p(this.g, k.id, k, new w24(resultCallback, i2, (byte) 0));
        }
    }

    public final void q(int i, ResultCallback resultCallback) {
        m4d k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long i2 = i(i);
        if (i2 == 0) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        Bitmap bitmap = (Bitmap) tg2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = f6i.b("thumb_" + i2);
        }
        if (bitmap != null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), bitmap));
                return;
            }
            return;
        }
        TLRPC.Document document = k.document;
        if (document == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), null));
            }
        } else {
            au5 c = au5.c(pg4.y(document.thumbs, ex7.V1, false, null, false), k.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.C1 = false;
            imageReceiver.b0(c, "120_140", null, null, null, 1);
            imageReceiver.k1 = new k12((Object) resultCallback, i2, (byte) 5);
            zt5.z().J(imageReceiver, null);
        }
    }

    public y24(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public y24(int i, ezb ezbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = ezbVar.gift.slug;
        this.c = fne.c(ezbVar);
        this.d = ezbVar;
        x24 x24Var = new x24();
        x24Var.c = ezbVar;
        x24Var.d = 0;
        arrayList.add(x24Var);
        x24 x24Var2 = new x24();
        x24Var2.c = ezbVar;
        x24Var2.d = 1;
        arrayList.add(x24Var2);
    }
}
