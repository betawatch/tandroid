// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xxd extends dae {
    private static final xxd zzb;
    private bbe zzd = pie.e;

    static {
        xxd xxdVar = new xxd();
        zzb = xxdVar;
        dae.k(xxd.class, xxdVar);
    }

    public static qxd n() {
        return (qxd) zzb.f();
    }

    public static void o(xxd xxdVar, ArrayList arrayList) {
        bbe bbeVar = xxdVar.zzd;
        if (!((b0e) bbeVar).a) {
            bbeVar = bbeVar.zzd(bbeVar.size() << 1);
            xxdVar.zzd = bbeVar;
        }
        Charset charset = ibe.a;
        int size = arrayList.size();
        if (bbeVar instanceof ArrayList) {
            ((ArrayList) bbeVar).ensureCapacity(bbeVar.size() + size);
        } else if (bbeVar instanceof pie) {
            pie pieVar = (pie) bbeVar;
            int i = pieVar.c + size;
            int length = pieVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    pieVar.b = Arrays.copyOf(pieVar.b, length);
                } else {
                    pieVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = bbeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = te4.n(bbeVar.size() - size2, "Element at index ", " is null.");
                int size4 = bbeVar.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        w3d.j(n);
                        return;
                    }
                    bbeVar.remove(size4);
                }
            } else {
                bbeVar.add(obj);
            }
        }
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", jxd.class});
        }
        if (i2 == 3) {
            return new xxd();
        }
        if (i2 == 4) {
            return new qxd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
