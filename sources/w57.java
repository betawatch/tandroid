// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class w57 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ut7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ w57(g67 g67Var, String str, boolean z, TLRPC.User user, String str2, gk7 gk7Var, String str3) {
        this.c = g67Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = gk7Var;
        this.f = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean[] zArr;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Serializable serializable = this.f;
        Object obj3 = this.e;
        Serializable serializable2 = this.d;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                ul.e3(new cv6((g67) ut7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (gk7) obj, (String) serializable, (byte) 4));
                break;
            default:
                vea veaVar = (vea) ut7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                hea heaVar = (hea) obj;
                boolean z = this.b;
                if (tL_error != null && eg4.r(tL_error.text)) {
                    int c = eg4.c(tL_error.text);
                    if (arrayList == null) {
                        if (heaVar != null) {
                            if (!((c < 0 || (zArr = heaVar.s) == null || c >= zArr.length) ? heaVar.r : zArr[c])) {
                                if (c < 0) {
                                    heaVar.r = true;
                                } else {
                                    boolean[] zArr2 = heaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[heaVar.x.size()];
                                        heaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                ul.e3(new p65(veaVar, tLObject2, c, heaVar, arrayList2, z, (byte) 4));
                                break;
                            }
                        }
                    } else {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            int i = 0;
                            while (i < arrayList4.size()) {
                                arrayList4.set(i, c == i ? arrayList4.get(i) : null);
                                i++;
                            }
                        }
                        veaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, heaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                ul.e3(new hda(veaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ w57(vea veaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, hea heaVar, boolean z) {
        this.c = veaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = heaVar;
        this.b = z;
    }
}
