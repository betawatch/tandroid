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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ au9 c;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl d;

    public /* synthetic */ x1b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, ArrayList arrayList, au9 au9Var, byte b) {
        this.a = b;
        this.d = shortcutInfoCompatSaverImpl;
        this.b = arrayList;
        this.c = au9Var;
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
        u1b u1bVar;
        sm8[] sm8VarArr;
        PersistableBundle persistableBundle;
        byte b = this.a;
        au9 au9Var = this.c;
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
                    vk6 vk6Var = (vk6) shortcutInfoCompatSaverImpl.c.remove(str3);
                    if (vk6Var != null) {
                        vk6Var.cancel(false);
                    }
                }
                shortcutInfoCompatSaverImpl.h(au9Var);
                break;
            default:
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    u1b u1bVar2 = (u1b) obj2;
                    Set set = u1bVar2.j;
                    if (set != null && !set.isEmpty()) {
                        IconCompat iconCompat = u1bVar2.h;
                        if (iconCompat != null) {
                            int i3 = iconCompat.i();
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    str = shortcutInfoCompatSaverImpl.a.getResources().getResourceName(iconCompat.g());
                                    str2 = null;
                                    u1bVar = new u1b();
                                    u1bVar.a = u1bVar2.a;
                                    u1bVar.b = u1bVar2.b;
                                    Intent[] intentArr = u1bVar2.c;
                                    u1bVar.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                                    u1bVar.d = u1bVar2.d;
                                    u1bVar.e = u1bVar2.e;
                                    u1bVar.f = u1bVar2.f;
                                    u1bVar.g = u1bVar2.g;
                                    u1bVar.h = u1bVar2.h;
                                    u1bVar.k = u1bVar2.k;
                                    u1bVar.l = u1bVar2.l;
                                    u1bVar.m = u1bVar2.m;
                                    sm8VarArr = u1bVar2.i;
                                    if (sm8VarArr != null) {
                                        u1bVar.i = (sm8[]) Arrays.copyOf(sm8VarArr, sm8VarArr.length);
                                    }
                                    if (u1bVar2.j != null) {
                                        u1bVar.j = new HashSet(u1bVar2.j);
                                    }
                                    persistableBundle = u1bVar2.n;
                                    if (persistableBundle != null) {
                                        u1bVar.n = persistableBundle;
                                    }
                                    u1bVar.h = null;
                                    if (TextUtils.isEmpty(u1bVar.e)) {
                                        no6.j("Shortcut must have a non-empty label");
                                        break;
                                    } else {
                                        Intent[] intentArr2 = u1bVar.c;
                                        if (intentArr2 == null || intentArr2.length == 0) {
                                            no6.j("Shortcut must have an intent");
                                            break;
                                        } else {
                                            a2b a2bVar = new a2b(u1bVar, str, str2);
                                            Bitmap f = str2 != null ? u1bVar2.h.f() : null;
                                            String str4 = u1bVar2.b;
                                            shortcutInfoCompatSaverImpl.b.put(str4, a2bVar);
                                            if (f != null) {
                                                y15 y15Var = new y15((Object) shortcutInfoCompatSaverImpl, (Parcelable) f, (Object) str2, (byte) 14);
                                                au9 au9Var2 = new au9();
                                                shortcutInfoCompatSaverImpl.e.submit(new dwf((Object) au9Var2, (Object) y15Var, (byte) 12));
                                                vk6 vk6Var2 = (vk6) shortcutInfoCompatSaverImpl.c.put(str4, au9Var2);
                                                if (vk6Var2 != null) {
                                                    vk6Var2.cancel(false);
                                                }
                                                au9Var2.b(new p12(this, str4, au9Var2, (byte) 3), shortcutInfoCompatSaverImpl.d);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            str2 = new File(shortcutInfoCompatSaverImpl.g, UUID.randomUUID().toString()).getAbsolutePath();
                            str = null;
                            u1bVar = new u1b();
                            u1bVar.a = u1bVar2.a;
                            u1bVar.b = u1bVar2.b;
                            Intent[] intentArr3 = u1bVar2.c;
                            u1bVar.c = (Intent[]) Arrays.copyOf(intentArr3, intentArr3.length);
                            u1bVar.d = u1bVar2.d;
                            u1bVar.e = u1bVar2.e;
                            u1bVar.f = u1bVar2.f;
                            u1bVar.g = u1bVar2.g;
                            u1bVar.h = u1bVar2.h;
                            u1bVar.k = u1bVar2.k;
                            u1bVar.l = u1bVar2.l;
                            u1bVar.m = u1bVar2.m;
                            sm8VarArr = u1bVar2.i;
                            if (sm8VarArr != null) {
                            }
                            if (u1bVar2.j != null) {
                            }
                            persistableBundle = u1bVar2.n;
                            if (persistableBundle != null) {
                            }
                            u1bVar.h = null;
                            if (TextUtils.isEmpty(u1bVar.e)) {
                            }
                        }
                        str = null;
                        str2 = null;
                        u1bVar = new u1b();
                        u1bVar.a = u1bVar2.a;
                        u1bVar.b = u1bVar2.b;
                        Intent[] intentArr32 = u1bVar2.c;
                        u1bVar.c = (Intent[]) Arrays.copyOf(intentArr32, intentArr32.length);
                        u1bVar.d = u1bVar2.d;
                        u1bVar.e = u1bVar2.e;
                        u1bVar.f = u1bVar2.f;
                        u1bVar.g = u1bVar2.g;
                        u1bVar.h = u1bVar2.h;
                        u1bVar.k = u1bVar2.k;
                        u1bVar.l = u1bVar2.l;
                        u1bVar.m = u1bVar2.m;
                        sm8VarArr = u1bVar2.i;
                        if (sm8VarArr != null) {
                        }
                        if (u1bVar2.j != null) {
                        }
                        persistableBundle = u1bVar2.n;
                        if (persistableBundle != null) {
                        }
                        u1bVar.h = null;
                        if (TextUtils.isEmpty(u1bVar.e)) {
                        }
                    }
                }
                shortcutInfoCompatSaverImpl.h(au9Var);
                break;
        }
    }
}
