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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ wd6(int i, TLObject tLObject) {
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
        nrd nrdVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.I1;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    q57.e0(i).I0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.I1;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    q57.e0(i2).I0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                ord.C[i3] = false;
                if (tLObject3 instanceof uhc) {
                    uhc uhcVar = (uhc) tLObject3;
                    ord.E[i3] = uhcVar.hash;
                    ord.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = ord.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        nrd nrdVar2 = (nrd) ord.F.get(i4);
                        if (nrdVar2.J != null && nrdVar2.I == i3) {
                            arrayList2.add(nrdVar2);
                        } else if (nrdVar2.f0 != null) {
                            for (int i5 = 0; i5 < nrdVar2.f0.size(); i5++) {
                                mrd mrdVar = (mrd) nrdVar2.f0.get(i5);
                                if (mrdVar.r != null && mrdVar.t == i3) {
                                    arrayList2.add(mrdVar);
                                }
                            }
                        }
                    }
                    int size2 = uhcVar.themes.size();
                    boolean z2 = false;
                    for (int i6 = 0; i6 < size2; i6++) {
                        TLRPC.TL_theme tL_theme = uhcVar.themes.get(i6);
                        if (tL_theme != null) {
                            if (tL_theme.isDefault) {
                                arrayList.add(tL_theme);
                            }
                            ArrayList<TLRPC.ThemeSettings> arrayList3 = tL_theme.settings;
                            if (arrayList3 == null || arrayList3.size() <= 0) {
                                String str3 = "remote" + tL_theme.id;
                                HashMap hashMap = ord.H;
                                nrd nrdVar3 = (nrd) hashMap.get(str3);
                                if (nrdVar3 == null) {
                                    nrdVar3 = new nrd();
                                    nrdVar3.I = i3;
                                    nrdVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    ord.F.add(nrdVar3);
                                    ord.G.add(nrdVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(nrdVar3);
                                }
                                nrdVar3.a = tL_theme.title;
                                nrdVar3.J = tL_theme;
                                hashMap.put(nrdVar3.k(), nrdVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.get(i7);
                                    if (themeSettings != null && (p0 = ord.p0(themeSettings)) != null && (nrdVar = (nrd) ord.H.get(p0)) != null && nrdVar.f0 != null) {
                                        mrd mrdVar2 = (mrd) nrdVar.g0.get(tL_theme.id);
                                        if (mrdVar2 != null) {
                                            if (!nrd.a(mrdVar2, themeSettings)) {
                                                nrd.g(mrdVar2, themeSettings);
                                                nrd nrdVar4 = ord.I;
                                                if (nrdVar4 == nrdVar && nrdVar4.c0 == mrdVar2.a) {
                                                    ord.s1(false, false);
                                                    nrd nrdVar5 = ord.I;
                                                    ord.K1(nrdVar5, ord.J == nrdVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                                            mrdVar2.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                                            arrayList2.remove(mrdVar2);
                                        } else {
                                            mrdVar2 = nrdVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(mrdVar2.o);
                                        }
                                        mrdVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof nrd) {
                            nrd nrdVar6 = (nrd) obj;
                            nrdVar6.s();
                            ord.G.remove(nrdVar6);
                            HashMap hashMap2 = ord.H;
                            hashMap2.remove(nrdVar6.a);
                            jrd jrdVar = nrdVar6.m0;
                            if (jrdVar != null) {
                                jrdVar.a();
                            }
                            ord.F.remove(nrdVar6);
                            new File(nrdVar6.b).delete();
                            if (ord.K == nrdVar6) {
                                ord.K = ord.L;
                            } else if (ord.J == nrdVar6) {
                                ord.J = (nrd) hashMap2.get("Dark Blue");
                                z = true;
                                if (ord.I == nrdVar6) {
                                    ord.q(z ? ord.J : ord.K, true, z);
                                }
                            }
                            z = false;
                            if (ord.I == nrdVar6) {
                            }
                        } else if (obj instanceof mrd) {
                            mrd mrdVar3 = (mrd) obj;
                            if (ord.i0(mrdVar3.b, mrdVar3, false) && ord.I == mrdVar3.b) {
                                ord.s1(false, false);
                                nrd nrdVar7 = ord.I;
                                ord.K1(nrdVar7, ord.J == nrdVar7, -1, null);
                            }
                        }
                    }
                    ord.x1(true, false);
                    Collections.sort(ord.F, new rfa((byte) 16));
                    if (z2) {
                        e38.e().k(e38.x4, new Object[0]);
                    }
                    q57 e0 = q57.e0(i3);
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
                        e0.E0.clear();
                        e38.e().k(e38.d5, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new si2(b64.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            b64 c = b64.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            si2 si2Var = new si2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(si2Var);
                            }
                        }
                        fj2.s.b(new is(e0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wd6(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
