// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wld implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf4 b;

    public /* synthetic */ wld(yf4 yf4Var, byte b) {
        this.a = b;
        this.b = yf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final yf4 yf4Var = this.b;
        switch (b) {
            case 0:
                if (!yf4Var.c) {
                    yf4Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (zld zldVar : ((HashMap) yf4Var.d).values()) {
                        if (!TextUtils.isEmpty(zldVar.b) && currentTimeMillis - zldVar.a <= 604800000) {
                            arrayList.add(0, zldVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() { // from class: xld
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        yf4 yf4Var2 = yf4Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    zld zldVar2 = (zld) arrayList2.get(i);
                                                    ((HashMap) yf4Var2.d).put(zldVar2.b, zldVar2);
                                                }
                                                yf4Var2.a = true;
                                                yf4Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(ok4.B(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        tk4.g(e, true);
                                                        yf4Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                yld yldVar = new yld();
                                                yldVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(yldVar.getObjectSize());
                                                yldVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    tk4.g(e2, true);
                                                }
                                                cn.g3(new wld(yf4Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() { // from class: xld
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            yf4 yf4Var2 = yf4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        zld zldVar2 = (zld) arrayList2.get(i);
                                        ((HashMap) yf4Var2.d).put(zldVar2.b, zldVar2);
                                    }
                                    yf4Var2.a = true;
                                    yf4Var2.b = false;
                                    break;
                                default:
                                    File file = new File(ok4.B(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            tk4.g(e, true);
                                            yf4Var2.c = false;
                                            return;
                                        }
                                    }
                                    yld yldVar = new yld();
                                    yldVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(yldVar.getObjectSize());
                                    yldVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        tk4.g(e2, true);
                                    }
                                    cn.g3(new wld(yf4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(ok4.B(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        yld yldVar = new yld();
                        yldVar.readParams(serializedData, true);
                        arrayList2.addAll(yldVar.a);
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                    cn.g3(new Runnable() { // from class: xld
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            yf4 yf4Var2 = yf4Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        zld zldVar2 = (zld) arrayList22.get(i);
                                        ((HashMap) yf4Var2.d).put(zldVar2.b, zldVar2);
                                    }
                                    yf4Var2.a = true;
                                    yf4Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(ok4.B(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            tk4.g(e2, true);
                                            yf4Var2.c = false;
                                            return;
                                        }
                                    }
                                    yld yldVar2 = new yld();
                                    yldVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(yldVar2.getObjectSize());
                                    yldVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        tk4.g(e22, true);
                                    }
                                    cn.g3(new wld(yf4Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    yf4Var.a = true;
                    break;
                }
            default:
                yf4Var.c = false;
                break;
        }
    }
}
