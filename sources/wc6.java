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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ wc6(int i, TLObject tLObject) {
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
        String o0;
        i6c i6cVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.G1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    l47.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.G1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    l47.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                j6c.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    j6c.E[i3] = tL_themes.hash;
                    j6c.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = j6c.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        i6c i6cVar2 = (i6c) j6c.F.get(i4);
                        if (i6cVar2.J != null && i6cVar2.I == i3) {
                            arrayList2.add(i6cVar2);
                        } else if (i6cVar2.f0 != null) {
                            for (int i5 = 0; i5 < i6cVar2.f0.size(); i5++) {
                                h6c h6cVar = (h6c) i6cVar2.f0.get(i5);
                                if (h6cVar.r != null && h6cVar.t == i3) {
                                    arrayList2.add(h6cVar);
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
                                HashMap hashMap = j6c.H;
                                i6c i6cVar3 = (i6c) hashMap.get(str3);
                                if (i6cVar3 == null) {
                                    i6cVar3 = new i6c();
                                    i6cVar3.I = i3;
                                    i6cVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    j6c.F.add(i6cVar3);
                                    j6c.G.add(i6cVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(i6cVar3);
                                }
                                i6cVar3.a = tL_theme.title;
                                i6cVar3.J = tL_theme;
                                hashMap.put(i6cVar3.k(), i6cVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (o0 = j6c.o0(themeSettings)) != null && (i6cVar = (i6c) j6c.H.get(o0)) != null && i6cVar.f0 != null) {
                                        h6c h6cVar2 = (h6c) i6cVar.g0.get(tL_theme.id);
                                        if (h6cVar2 != null) {
                                            if (!i6c.a(h6cVar2, themeSettings)) {
                                                i6c.g(h6cVar2, themeSettings);
                                                i6c i6cVar4 = j6c.I;
                                                if (i6cVar4 == i6cVar && i6cVar4.c0 == h6cVar2.a) {
                                                    j6c.r1(false, false);
                                                    i6c i6cVar5 = j6c.I;
                                                    j6c.J1(i6cVar5, j6c.J == i6cVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            h6cVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(h6cVar2);
                                        } else {
                                            h6cVar2 = i6cVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(h6cVar2.o);
                                        }
                                        h6cVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof i6c) {
                            i6c i6cVar6 = (i6c) obj;
                            i6cVar6.s();
                            j6c.G.remove(i6cVar6);
                            HashMap hashMap2 = j6c.H;
                            hashMap2.remove(i6cVar6.a);
                            e6c e6cVar = i6cVar6.m0;
                            if (e6cVar != null) {
                                e6cVar.a();
                            }
                            j6c.F.remove(i6cVar6);
                            new File(i6cVar6.b).delete();
                            if (j6c.K == i6cVar6) {
                                j6c.K = j6c.L;
                            } else if (j6c.J == i6cVar6) {
                                j6c.J = (i6c) hashMap2.get("Dark Blue");
                                z = true;
                                if (j6c.I == i6cVar6) {
                                    j6c.q(z ? j6c.J : j6c.K, true, z);
                                }
                            }
                            z = false;
                            if (j6c.I == i6cVar6) {
                            }
                        } else if (obj instanceof h6c) {
                            h6c h6cVar3 = (h6c) obj;
                            if (j6c.h0(h6cVar3.b, h6cVar3, false) && j6c.I == h6cVar3.b) {
                                j6c.r1(false, false);
                                i6c i6cVar7 = j6c.I;
                                j6c.J1(i6cVar7, j6c.J == i6cVar7, -1, null);
                            }
                        }
                    }
                    j6c.w1(true, false);
                    Collections.sort(j6c.F, new lfa((byte) 14));
                    if (z2) {
                        v18.e().k(v18.t4, new Object[0]);
                    }
                    l47 d0 = l47.d0(i3);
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
                        d0.E0.clear();
                        v18.e().k(v18.Z4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new xh2(a54.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            a54 c = a54.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            xh2 xh2Var = new xh2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(xh2Var);
                            }
                        }
                        ki2.s.b(new kr(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wc6(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
