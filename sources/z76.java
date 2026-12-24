// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ z76(int i, TLObject tLObject) {
        this.a = (byte) 2;
        this.c = i;
        this.b = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String p0;
        o0c o0cVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.G1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    uz6.e0(i).I0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.G1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    uz6.e0(i2).I0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                p0c.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    p0c.E[i3] = tL_themes.hash;
                    p0c.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = p0c.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        o0c o0cVar2 = (o0c) p0c.F.get(i4);
                        if (o0cVar2.G != null && o0cVar2.F == i3) {
                            arrayList2.add(o0cVar2);
                        } else if (o0cVar2.c0 != null) {
                            for (int i5 = 0; i5 < o0cVar2.c0.size(); i5++) {
                                n0c n0cVar = (n0c) o0cVar2.c0.get(i5);
                                if (n0cVar.r != null && n0cVar.t == i3) {
                                    arrayList2.add(n0cVar);
                                }
                            }
                        }
                    }
                    int size2 = tL_themes.themes.size();
                    boolean z2 = false;
                    for (int i6 = 0; i6 < size2; i6++) {
                        TLRPC.TL_theme tL_theme = tL_themes.themes.get(i6);
                        if (tL_theme != null) {
                            if (tL_theme.isDefault) {
                                arrayList.add(tL_theme);
                            }
                            ArrayList<TLRPC.ThemeSettings> arrayList3 = tL_theme.settings;
                            if (arrayList3 == null || arrayList3.size() <= 0) {
                                String str3 = "remote" + tL_theme.id;
                                HashMap hashMap = p0c.H;
                                o0c o0cVar3 = (o0c) hashMap.get(str3);
                                if (o0cVar3 == null) {
                                    o0cVar3 = new o0c();
                                    o0cVar3.F = i3;
                                    o0cVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    p0c.F.add(o0cVar3);
                                    p0c.G.add(o0cVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(o0cVar3);
                                }
                                o0cVar3.a = tL_theme.title;
                                o0cVar3.G = tL_theme;
                                hashMap.put(o0cVar3.k(), o0cVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (p0 = p0c.p0(themeSettings)) != null && (o0cVar = (o0c) p0c.H.get(p0)) != null && o0cVar.c0 != null) {
                                        n0c n0cVar2 = (n0c) o0cVar.d0.get(tL_theme.id);
                                        if (n0cVar2 != null) {
                                            if (!o0c.a(n0cVar2, themeSettings)) {
                                                o0c.g(n0cVar2, themeSettings);
                                                o0c o0cVar4 = p0c.I;
                                                if (o0cVar4 == o0cVar && o0cVar4.Z == n0cVar2.a) {
                                                    p0c.r1(false, false);
                                                    o0c o0cVar5 = p0c.I;
                                                    p0c.J1(o0cVar5, p0c.J == o0cVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            n0cVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(n0cVar2);
                                        } else {
                                            n0cVar2 = o0cVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(n0cVar2.o);
                                        }
                                        n0cVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof o0c) {
                            o0c o0cVar6 = (o0c) obj;
                            o0cVar6.s();
                            p0c.G.remove(o0cVar6);
                            HashMap hashMap2 = p0c.H;
                            hashMap2.remove(o0cVar6.a);
                            j0c j0cVar = o0cVar6.j0;
                            if (j0cVar != null) {
                                j0cVar.a();
                            }
                            p0c.F.remove(o0cVar6);
                            new File(o0cVar6.b).delete();
                            if (p0c.K == o0cVar6) {
                                p0c.K = p0c.L;
                            } else if (p0c.J == o0cVar6) {
                                p0c.J = (o0c) hashMap2.get("Dark Blue");
                                z = true;
                                if (p0c.I == o0cVar6) {
                                    p0c.q(z ? p0c.J : p0c.K, true, z);
                                }
                            }
                            z = false;
                            if (p0c.I == o0cVar6) {
                            }
                        } else if (obj instanceof n0c) {
                            n0c n0cVar3 = (n0c) obj;
                            if (p0c.i0(n0cVar3.b, n0cVar3, false) && p0c.I == n0cVar3.b) {
                                p0c.r1(false, false);
                                o0c o0cVar7 = p0c.I;
                                p0c.J1(o0cVar7, p0c.J == o0cVar7, -1, null);
                            }
                        }
                    }
                    p0c.w1(true, false);
                    Collections.sort(p0c.F, new jla((byte) 12));
                    if (z2) {
                        xw7.e().k(xw7.w4, new Object[0]);
                    }
                    uz6 e0 = uz6.e0(i3);
                    SharedPreferences.Editor edit = a.b.getSharedPreferences("emojithemes_config_" + i3, 0).edit();
                    edit.putInt("count", arrayList.size());
                    for (int i9 = 0; i9 < arrayList.size(); i9++) {
                        TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) arrayList.get(i9);
                        SerializedData serializedData = new SerializedData(tL_theme2.getObjectSize());
                        tL_theme2.serializeToStream(serializedData);
                        edit.putString("theme_" + i9, Utilities.f(serializedData.toByteArray()));
                    }
                    edit.apply();
                    if (arrayList.isEmpty()) {
                        e0.B0.clear();
                        xw7.e().k(xw7.c5, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new ug2(e24.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            e24 c = e24.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            ug2 ug2Var = new ug2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(ug2Var);
                            }
                        }
                        hh2.s.b(new jr(e0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ z76(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
