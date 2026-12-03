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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ z46(int i, TLObject tLObject) {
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
        String q0;
        vtb vtbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    iw6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.C1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    iw6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                wtb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    wtb.E[i3] = tL_themes.hash;
                    wtb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = wtb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        vtb vtbVar2 = (vtb) wtb.F.get(i4);
                        if (vtbVar2.G != null && vtbVar2.F == i3) {
                            arrayList2.add(vtbVar2);
                        } else if (vtbVar2.c0 != null) {
                            for (int i5 = 0; i5 < vtbVar2.c0.size(); i5++) {
                                utb utbVar = (utb) vtbVar2.c0.get(i5);
                                if (utbVar.r != null && utbVar.t == i3) {
                                    arrayList2.add(utbVar);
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
                                HashMap hashMap = wtb.H;
                                vtb vtbVar3 = (vtb) hashMap.get(str3);
                                if (vtbVar3 == null) {
                                    vtbVar3 = new vtb();
                                    vtbVar3.F = i3;
                                    vtbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    wtb.F.add(vtbVar3);
                                    wtb.G.add(vtbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(vtbVar3);
                                }
                                vtbVar3.a = tL_theme.title;
                                vtbVar3.G = tL_theme;
                                hashMap.put(vtbVar3.k(), vtbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = wtb.q0(themeSettings)) != null && (vtbVar = (vtb) wtb.H.get(q0)) != null && vtbVar.c0 != null) {
                                        utb utbVar2 = (utb) vtbVar.d0.get(tL_theme.id);
                                        if (utbVar2 != null) {
                                            if (!vtb.a(utbVar2, themeSettings)) {
                                                vtb.g(utbVar2, themeSettings);
                                                vtb vtbVar4 = wtb.I;
                                                if (vtbVar4 == vtbVar && vtbVar4.Z == utbVar2.a) {
                                                    wtb.r1(false, false);
                                                    vtb vtbVar5 = wtb.I;
                                                    wtb.I1(vtbVar5, wtb.J == vtbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            utbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(utbVar2);
                                        } else {
                                            utbVar2 = vtbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(utbVar2.o);
                                        }
                                        utbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof vtb) {
                            vtb vtbVar6 = (vtb) obj;
                            vtbVar6.s();
                            wtb.G.remove(vtbVar6);
                            HashMap hashMap2 = wtb.H;
                            hashMap2.remove(vtbVar6.a);
                            rtb rtbVar = vtbVar6.j0;
                            if (rtbVar != null) {
                                rtbVar.a();
                            }
                            wtb.F.remove(vtbVar6);
                            new File(vtbVar6.b).delete();
                            if (wtb.K == vtbVar6) {
                                wtb.K = wtb.L;
                            } else if (wtb.J == vtbVar6) {
                                wtb.J = (vtb) hashMap2.get("Dark Blue");
                                z = true;
                                if (wtb.I == vtbVar6) {
                                    wtb.t(z ? wtb.J : wtb.K, true, z);
                                }
                            }
                            z = false;
                            if (wtb.I == vtbVar6) {
                            }
                        } else if (obj instanceof utb) {
                            utb utbVar3 = (utb) obj;
                            if (wtb.j0(utbVar3.b, utbVar3, false) && wtb.I == utbVar3.b) {
                                wtb.r1(false, false);
                                vtb vtbVar7 = wtb.I;
                                wtb.I1(vtbVar7, wtb.J == vtbVar7, -1, null);
                            }
                        }
                    }
                    wtb.w1(true, false);
                    Collections.sort(wtb.F, new ysa((byte) 7));
                    if (z2) {
                        es7.e().k(es7.r4, new Object[0]);
                    }
                    iw6 d0 = iw6.d0(i3);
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
                        d0.B0.clear();
                        es7.e().k(es7.X4, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new eg2(i14.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            i14 c = i14.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            eg2 eg2Var = new eg2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(eg2Var);
                            }
                        }
                        rg2.s.b(new wq(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ z46(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
