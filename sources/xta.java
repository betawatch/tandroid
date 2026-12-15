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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ pm9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ xta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, pm9 pm9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = pm9Var;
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
        uta utaVar;
        uf8[] uf8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        pm9 pm9Var = this.c;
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
                    qe6 qe6Var = (qe6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (qe6Var != null) {
                        qe6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(pm9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    uta utaVar2 = (uta) obj2;
                    Set set = utaVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = utaVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    utaVar = new uta();
                                    utaVar.a = utaVar2.a;
                                    utaVar.b = utaVar2.b;
                                    Intent[] intentArr = utaVar2.c;
                                    utaVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    utaVar.d = utaVar2.d;
                                    utaVar.e = utaVar2.e;
                                    utaVar.f = utaVar2.f;
                                    utaVar.g = utaVar2.g;
                                    utaVar.h = utaVar2.h;
                                    utaVar.k = utaVar2.k;
                                    utaVar.l = utaVar2.l;
                                    utaVar.m = utaVar2.m;
                                    uf8VarArr = utaVar2.i;
                                    if (uf8VarArr != null) {
                                        utaVar.i = (uf8[]) Arrays.copyOf(uf8VarArr, uf8VarArr.length);
                                    }
                                    if (utaVar2.j != null) {
                                        utaVar.j = new HashSet(utaVar2.j);
                                    }
                                    persistableBundle = utaVar2.n;
                                    if (persistableBundle != null) {
                                        utaVar.n = persistableBundle;
                                    }
                                    utaVar.h = null;
                                    if (TextUtils.isEmpty(utaVar.e)) {
                                        ji6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = utaVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            ji6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            aua auaVar = new aua(utaVar, str, str2);
                                            Bitmap f = str2 != null ? utaVar2.h.f() : null;
                                            String str4 = utaVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, auaVar);
                                            if (f != null) {
                                                p1e p1eVar = new p1e((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 11);
                                                pm9 pm9Var2 = new pm9();
                                                shortcutInfoCompatSaverImpl.e.submit(new yw4((Object) pm9Var2, (Object) p1eVar, (byte) 14));
                                                qe6 qe6Var2 = (qe6) shortcutInfoCompatSaverImpl.c.put(str4, pm9Var2);
                                                if (qe6Var2 != null) {
                                                    qe6Var2.cancel(false);
                                                }
                                                pm9Var2.b(new b02(this, str4, pm9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            utaVar = new uta();
                            utaVar.a = utaVar2.a;
                            utaVar.b = utaVar2.b;
                            Intent[] intentArr3 = utaVar2.c;
                            utaVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            utaVar.d = utaVar2.d;
                            utaVar.e = utaVar2.e;
                            utaVar.f = utaVar2.f;
                            utaVar.g = utaVar2.g;
                            utaVar.h = utaVar2.h;
                            utaVar.k = utaVar2.k;
                            utaVar.l = utaVar2.l;
                            utaVar.m = utaVar2.m;
                            uf8VarArr = utaVar2.i;
                            if (uf8VarArr != null) {
                            }
                            if (utaVar2.j != null) {
                            }
                            persistableBundle = utaVar2.n;
                            if (persistableBundle != null) {
                            }
                            utaVar.h = null;
                            if (TextUtils.isEmpty(utaVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        utaVar = new uta();
                        utaVar.a = utaVar2.a;
                        utaVar.b = utaVar2.b;
                        Intent[] intentArr32 = utaVar2.c;
                        utaVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        utaVar.d = utaVar2.d;
                        utaVar.e = utaVar2.e;
                        utaVar.f = utaVar2.f;
                        utaVar.g = utaVar2.g;
                        utaVar.h = utaVar2.h;
                        utaVar.k = utaVar2.k;
                        utaVar.l = utaVar2.l;
                        utaVar.m = utaVar2.m;
                        uf8VarArr = utaVar2.i;
                        if (uf8VarArr != null) {
                        }
                        if (utaVar2.j != null) {
                        }
                        persistableBundle = utaVar2.n;
                        if (persistableBundle != null) {
                        }
                        utaVar.h = null;
                        if (TextUtils.isEmpty(utaVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(pm9Var);
                break;
        }
    }
}
