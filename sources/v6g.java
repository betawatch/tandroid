// default package

import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class v6g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j84 b;

    public /* synthetic */ v6g(j84 j84Var, byte b) {
        this.a = b;
        this.b = j84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final j84 j84Var = this.b;
        switch (b) {
            case 0:
                if (!j84Var.c) {
                    j84Var.c = true;
                    long currentTimeMillis = System.currentTimeMillis();
                    final ArrayList arrayList = new ArrayList();
                    for (y6g y6gVar : ((HashMap) j84Var.d).values()) {
                        if (!TextUtils.isEmpty(y6gVar.b) && currentTimeMillis - y6gVar.a <= 604800000) {
                            arrayList.add(0, y6gVar);
                            if (arrayList.size() >= 100) {
                                Utilities.e.b(new Runnable() { // from class: w6g
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ArrayList arrayList2 = arrayList;
                                        j84 j84Var2 = j84Var;
                                        switch (b4) {
                                            case 0:
                                                for (int i = 0; i < arrayList2.size(); i++) {
                                                    y6g y6gVar2 = (y6g) arrayList2.get(i);
                                                    ((HashMap) j84Var2.d).put(y6gVar2.b, y6gVar2);
                                                }
                                                j84Var2.a = true;
                                                j84Var2.b = false;
                                                break;
                                            default:
                                                File file = new File(sc4.B(4), "webmetacache.dat");
                                                if (!file.exists()) {
                                                    try {
                                                        file.createNewFile();
                                                    } catch (Exception e) {
                                                        xc4.g(e, true);
                                                        j84Var2.c = false;
                                                        return;
                                                    }
                                                }
                                                x6g x6gVar = new x6g();
                                                x6gVar.a.addAll(arrayList2);
                                                SerializedData serializedData = new SerializedData(x6gVar.getObjectSize());
                                                x6gVar.serializeToStream(serializedData);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                                    fileOutputStream.write(serializedData.toByteArray());
                                                    fileOutputStream.close();
                                                } catch (Exception e2) {
                                                    xc4.g(e2, true);
                                                }
                                                pm.h3(new v6g(j84Var2, (byte) 2));
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        }
                    }
                    Utilities.e.b(new Runnable() { // from class: w6g
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ArrayList arrayList2 = arrayList;
                            j84 j84Var2 = j84Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList2.size(); i++) {
                                        y6g y6gVar2 = (y6g) arrayList2.get(i);
                                        ((HashMap) j84Var2.d).put(y6gVar2.b, y6gVar2);
                                    }
                                    j84Var2.a = true;
                                    j84Var2.b = false;
                                    break;
                                default:
                                    File file = new File(sc4.B(4), "webmetacache.dat");
                                    if (!file.exists()) {
                                        try {
                                            file.createNewFile();
                                        } catch (Exception e) {
                                            xc4.g(e, true);
                                            j84Var2.c = false;
                                            return;
                                        }
                                    }
                                    x6g x6gVar = new x6g();
                                    x6gVar.a.addAll(arrayList2);
                                    SerializedData serializedData = new SerializedData(x6gVar.getObjectSize());
                                    x6gVar.serializeToStream(serializedData);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        fileOutputStream.write(serializedData.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        xc4.g(e2, true);
                                    }
                                    pm.h3(new v6g(j84Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                File file = new File(sc4.B(4), "webmetacache.dat");
                if (file.exists()) {
                    final ArrayList arrayList2 = new ArrayList();
                    try {
                        SerializedData serializedData = new SerializedData(file);
                        x6g x6gVar = new x6g();
                        x6gVar.readParams(serializedData, true);
                        arrayList2.addAll(x6gVar.a);
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                    pm.h3(new Runnable() { // from class: w6g
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ArrayList arrayList22 = arrayList2;
                            j84 j84Var2 = j84Var;
                            switch (b4) {
                                case 0:
                                    for (int i = 0; i < arrayList22.size(); i++) {
                                        y6g y6gVar2 = (y6g) arrayList22.get(i);
                                        ((HashMap) j84Var2.d).put(y6gVar2.b, y6gVar2);
                                    }
                                    j84Var2.a = true;
                                    j84Var2.b = false;
                                    break;
                                default:
                                    File file2 = new File(sc4.B(4), "webmetacache.dat");
                                    if (!file2.exists()) {
                                        try {
                                            file2.createNewFile();
                                        } catch (Exception e2) {
                                            xc4.g(e2, true);
                                            j84Var2.c = false;
                                            return;
                                        }
                                    }
                                    x6g x6gVar2 = new x6g();
                                    x6gVar2.a.addAll(arrayList22);
                                    SerializedData serializedData2 = new SerializedData(x6gVar2.getObjectSize());
                                    x6gVar2.serializeToStream(serializedData2);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                        fileOutputStream.write(serializedData2.toByteArray());
                                        fileOutputStream.close();
                                    } catch (Exception e22) {
                                        xc4.g(e22, true);
                                    }
                                    pm.h3(new v6g(j84Var2, (byte) 2));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    j84Var.a = true;
                    break;
                }
            default:
                j84Var.c = false;
                break;
        }
    }
}
