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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ y46(int i, TLObject tLObject) {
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
        wtb wtbVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hw6.d0(i).H0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.C1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    hw6.d0(i2).H0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                xtb.C[i3] = false;
                if (tLObject3 instanceof TL_account.TL_themes) {
                    TL_account.TL_themes tL_themes = (TL_account.TL_themes) tLObject3;
                    xtb.E[i3] = tL_themes.hash;
                    xtb.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = xtb.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        wtb wtbVar2 = (wtb) xtb.F.get(i4);
                        if (wtbVar2.G != null && wtbVar2.F == i3) {
                            arrayList2.add(wtbVar2);
                        } else if (wtbVar2.c0 != null) {
                            for (int i5 = 0; i5 < wtbVar2.c0.size(); i5++) {
                                vtb vtbVar = (vtb) wtbVar2.c0.get(i5);
                                if (vtbVar.r != null && vtbVar.t == i3) {
                                    arrayList2.add(vtbVar);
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
                                HashMap hashMap = xtb.H;
                                wtb wtbVar3 = (wtb) hashMap.get(str3);
                                if (wtbVar3 == null) {
                                    wtbVar3 = new wtb();
                                    wtbVar3.F = i3;
                                    wtbVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    xtb.F.add(wtbVar3);
                                    xtb.G.add(wtbVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(wtbVar3);
                                }
                                wtbVar3.a = tL_theme.title;
                                wtbVar3.G = tL_theme;
                                hashMap.put(wtbVar3.k(), wtbVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (q0 = xtb.q0(themeSettings)) != null && (wtbVar = (wtb) xtb.H.get(q0)) != null && wtbVar.c0 != null) {
                                        vtb vtbVar2 = (vtb) wtbVar.d0.get(tL_theme.id);
                                        if (vtbVar2 != null) {
                                            if (!wtb.a(vtbVar2, themeSettings)) {
                                                wtb.g(vtbVar2, themeSettings);
                                                wtb wtbVar4 = xtb.I;
                                                if (wtbVar4 == wtbVar && wtbVar4.Z == vtbVar2.a) {
                                                    xtb.r1(false, false);
                                                    wtb wtbVar5 = xtb.I;
                                                    xtb.I1(wtbVar5, xtb.J == wtbVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            vtbVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(vtbVar2);
                                        } else {
                                            vtbVar2 = wtbVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(vtbVar2.o);
                                        }
                                        vtbVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof wtb) {
                            wtb wtbVar6 = (wtb) obj;
                            wtbVar6.s();
                            xtb.G.remove(wtbVar6);
                            HashMap hashMap2 = xtb.H;
                            hashMap2.remove(wtbVar6.a);
                            rtb rtbVar = wtbVar6.j0;
                            if (rtbVar != null) {
                                rtbVar.a();
                            }
                            xtb.F.remove(wtbVar6);
                            new File(wtbVar6.b).delete();
                            if (xtb.K == wtbVar6) {
                                xtb.K = xtb.L;
                            } else if (xtb.J == wtbVar6) {
                                xtb.J = (wtb) hashMap2.get("Dark Blue");
                                z = true;
                                if (xtb.I == wtbVar6) {
                                    xtb.t(z ? xtb.J : xtb.K, true, z);
                                }
                            }
                            z = false;
                            if (xtb.I == wtbVar6) {
                            }
                        } else if (obj instanceof vtb) {
                            vtb vtbVar3 = (vtb) obj;
                            if (xtb.j0(vtbVar3.b, vtbVar3, false) && xtb.I == vtbVar3.b) {
                                xtb.r1(false, false);
                                wtb wtbVar7 = xtb.I;
                                xtb.I1(wtbVar7, xtb.J == wtbVar7, -1, null);
                            }
                        }
                    }
                    xtb.w1(true, false);
                    Collections.sort(xtb.F, new ysa((byte) 7));
                    if (z2) {
                        es7.e().k(es7.r4, new Object[0]);
                    }
                    hw6 d0 = hw6.d0(i3);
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
                        arrayList4.add(new dg2(h14.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            h14 c = h14.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            dg2 dg2Var = new dg2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(dg2Var);
                            }
                        }
                        qg2.s.c(new vq(d0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ y46(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
