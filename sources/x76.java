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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ x76(int i, TLObject tLObject) {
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
        zie zieVar;
        t1d t1dVar;
        switch (this.a) {
            case 0:
                TLObject tLObject = this.b;
                int i = this.c;
                String str = LaunchActivity.I1;
                if (emb.d(hqb.b, tLObject)) {
                    sy6.e0(i).I0(false, true, null);
                    break;
                }
                break;
            case 1:
                TLObject tLObject2 = this.b;
                int i2 = this.c;
                String str2 = LaunchActivity.I1;
                if (emb.d(hqb.b, tLObject2)) {
                    sy6.e0(i2).I0(false, true, null);
                    break;
                }
                break;
            default:
                int i3 = this.c;
                TLObject tLObject3 = this.b;
                aje.C[i3] = false;
                if (tLObject3 instanceof n4d) {
                    n4d n4dVar = (n4d) tLObject3;
                    aje.E[i3] = n4dVar.hash;
                    aje.D[i3] = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int size = aje.F.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        zie zieVar2 = (zie) aje.F.get(i4);
                        if (zieVar2.J != null && zieVar2.I == i3) {
                            arrayList2.add(zieVar2);
                        } else if (zieVar2.f0 != null) {
                            for (int i5 = 0; i5 < zieVar2.f0.size(); i5++) {
                                yie yieVar = (yie) zieVar2.f0.get(i5);
                                if (yieVar.r != null && yieVar.t == i3) {
                                    arrayList2.add(yieVar);
                                }
                            }
                        }
                    }
                    int size2 = n4dVar.themes.size();
                    boolean z2 = false;
                    for (int i6 = 0; i6 < size2; i6++) {
                        TLRPC.TL_theme tL_theme = n4dVar.themes.get(i6);
                        if (tL_theme != null) {
                            if (tL_theme.isDefault) {
                                arrayList.add(tL_theme);
                            }
                            ArrayList<hsc> arrayList3 = tL_theme.settings;
                            if (arrayList3 == null || arrayList3.size() <= 0) {
                                String str3 = "remote" + tL_theme.id;
                                HashMap hashMap = aje.H;
                                zie zieVar3 = (zie) hashMap.get(str3);
                                if (zieVar3 == null) {
                                    zieVar3 = new zie();
                                    zieVar3.I = i3;
                                    zieVar3.b = new File(a.h(), str3.concat(".attheme")).getAbsolutePath();
                                    aje.F.add(zieVar3);
                                    aje.G.add(zieVar3);
                                    z2 = true;
                                } else {
                                    arrayList2.remove(zieVar3);
                                }
                                zieVar3.a = tL_theme.title;
                                zieVar3.J = tL_theme;
                                hashMap.put(zieVar3.k(), zieVar3);
                            } else {
                                for (int i7 = 0; i7 < tL_theme.settings.size(); i7++) {
                                    hsc hscVar = tL_theme.settings.get(i7);
                                    if (hscVar != null && (p0 = aje.p0(hscVar)) != null && (zieVar = (zie) aje.H.get(p0)) != null && zieVar.f0 != null) {
                                        yie yieVar2 = (yie) zieVar.g0.get(tL_theme.id);
                                        if (yieVar2 != null) {
                                            if (!zie.a(yieVar2, hscVar)) {
                                                zie.g(yieVar2, hscVar);
                                                zie zieVar4 = aje.I;
                                                if (zieVar4 == zieVar && zieVar4.c0 == yieVar2.a) {
                                                    aje.s1(false, false);
                                                    zie zieVar5 = aje.I;
                                                    aje.K1(zieVar5, aje.J == zieVar5, -1, null);
                                                }
                                                z2 = true;
                                            }
                                            s1d s1dVar = hscVar.wallpaper;
                                            yieVar2.q = (s1dVar == null || (t1dVar = s1dVar.settings) == null || !t1dVar.motion) ? false : true;
                                            arrayList2.remove(yieVar2);
                                        } else {
                                            yieVar2 = zieVar.d(tL_theme, i3, i7);
                                            TextUtils.isEmpty(yieVar2.o);
                                        }
                                        yieVar2.z = tL_theme.isDefault;
                                    }
                                }
                            }
                        }
                    }
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        Object obj = arrayList2.get(i8);
                        if (obj instanceof zie) {
                            zie zieVar6 = (zie) obj;
                            zieVar6.s();
                            aje.G.remove(zieVar6);
                            HashMap hashMap2 = aje.H;
                            hashMap2.remove(zieVar6.a);
                            vie vieVar = zieVar6.m0;
                            if (vieVar != null) {
                                vieVar.a();
                            }
                            aje.F.remove(zieVar6);
                            new File(zieVar6.b).delete();
                            if (aje.K == zieVar6) {
                                aje.K = aje.L;
                            } else if (aje.J == zieVar6) {
                                aje.J = (zie) hashMap2.get("Dark Blue");
                                z = true;
                                if (aje.I == zieVar6) {
                                    aje.q(z ? aje.J : aje.K, true, z);
                                }
                            }
                            z = false;
                            if (aje.I == zieVar6) {
                            }
                        } else if (obj instanceof yie) {
                            yie yieVar3 = (yie) obj;
                            if (aje.i0(yieVar3.b, yieVar3, false) && aje.I == yieVar3.b) {
                                aje.s1(false, false);
                                zie zieVar7 = aje.I;
                                aje.K1(zieVar7, aje.J == zieVar7, -1, null);
                            }
                        }
                    }
                    aje.x1(true, false);
                    Collections.sort(aje.F, new v5a((byte) 17));
                    if (z2) {
                        yv7.e().k(yv7.x4, new Object[0]);
                    }
                    sy6 e0 = sy6.e0(i3);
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
                        yv7.e().k(yv7.d5, new Object[0]);
                        break;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new gg2(x24.b(i3)));
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            x24 c = x24.c(i3, (TLRPC.TL_theme) arrayList.get(i10));
                            gg2 gg2Var = new gg2(c);
                            if (c.f.size() >= 4) {
                                arrayList4.add(gg2Var);
                            }
                        }
                        sg2.s.b(new vr(e0, arrayList4, i3));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ x76(TLObject tLObject, int i, byte b) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
