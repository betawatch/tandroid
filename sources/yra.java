// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ tl9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ yra(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, tl9 tl9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = tl9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r9 != 5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0117 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        vra vraVar;
        of8[] of8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        tl9 tl9Var = this.c;
        ArrayList arrayList = this.b;
        ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = this.d;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str3 = (String) obj;
                    shortcutInfoCompatSaverImpl.b.remove(str3);
                    se6 se6Var = (se6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (se6Var != null) {
                        se6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(tl9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    vra vraVar2 = (vra) obj2;
                    Set set = vraVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = vraVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    vraVar = new vra();
                                    vraVar.a = vraVar2.a;
                                    vraVar.b = vraVar2.b;
                                    Intent[] intentArr = vraVar2.c;
                                    vraVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    vraVar.d = vraVar2.d;
                                    vraVar.e = vraVar2.e;
                                    vraVar.f = vraVar2.f;
                                    vraVar.g = vraVar2.g;
                                    vraVar.h = vraVar2.h;
                                    vraVar.k = vraVar2.k;
                                    vraVar.l = vraVar2.l;
                                    vraVar.m = vraVar2.m;
                                    of8VarArr = vraVar2.i;
                                    if (of8VarArr != null) {
                                        vraVar.i = (of8[]) Arrays.copyOf(of8VarArr, of8VarArr.length);
                                    }
                                    if (vraVar2.j != null) {
                                        vraVar.j = new HashSet(vraVar2.j);
                                    }
                                    persistableBundle = vraVar2.n;
                                    if (persistableBundle != null) {
                                        vraVar.n = persistableBundle;
                                    }
                                    vraVar.h = null;
                                    if (TextUtils.isEmpty(vraVar.e)) {
                                        ji6.l("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = vraVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            ji6.l("Shortcut must have an intent");
                                            break;
                                        } else {
                                            bsa bsaVar = new bsa(vraVar, str, str2);
                                            Bitmap f = str2 != null ? vraVar2.h.f() : null;
                                            String str4 = vraVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, bsaVar);
                                            if (f != null) {
                                                zx4 zx4Var = new zx4((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 14);
                                                tl9 tl9Var2 = new tl9();
                                                shortcutInfoCompatSaverImpl.e.submit(new zng((Object) tl9Var2, (Object) zx4Var, (byte) 12));
                                                se6 se6Var2 = (se6) shortcutInfoCompatSaverImpl.c.put(str4, tl9Var2);
                                                if (se6Var2 != null) {
                                                    se6Var2.cancel(false);
                                                }
                                                tl9Var2.b(new vz1(this, str4, tl9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            vraVar = new vra();
                            vraVar.a = vraVar2.a;
                            vraVar.b = vraVar2.b;
                            Intent[] intentArr3 = vraVar2.c;
                            vraVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            vraVar.d = vraVar2.d;
                            vraVar.e = vraVar2.e;
                            vraVar.f = vraVar2.f;
                            vraVar.g = vraVar2.g;
                            vraVar.h = vraVar2.h;
                            vraVar.k = vraVar2.k;
                            vraVar.l = vraVar2.l;
                            vraVar.m = vraVar2.m;
                            of8VarArr = vraVar2.i;
                            if (of8VarArr != null) {
                            }
                            if (vraVar2.j != null) {
                            }
                            persistableBundle = vraVar2.n;
                            if (persistableBundle != null) {
                            }
                            vraVar.h = null;
                            if (TextUtils.isEmpty(vraVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        vraVar = new vra();
                        vraVar.a = vraVar2.a;
                        vraVar.b = vraVar2.b;
                        Intent[] intentArr32 = vraVar2.c;
                        vraVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        vraVar.d = vraVar2.d;
                        vraVar.e = vraVar2.e;
                        vraVar.f = vraVar2.f;
                        vraVar.g = vraVar2.g;
                        vraVar.h = vraVar2.h;
                        vraVar.k = vraVar2.k;
                        vraVar.l = vraVar2.l;
                        vraVar.m = vraVar2.m;
                        of8VarArr = vraVar2.i;
                        if (of8VarArr != null) {
                        }
                        if (vraVar2.j != null) {
                        }
                        persistableBundle = vraVar2.n;
                        if (persistableBundle != null) {
                        }
                        vraVar.h = null;
                        if (TextUtils.isEmpty(vraVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(tl9Var);
                break;
        }
    }
}
