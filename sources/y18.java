// default package

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.SystemFonts;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y18 {
    public static final y18 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final nw3 d;

    static {
        y18 y18Var = new y18("roboto", "PhotoEditorTypefaceRoboto", new nw3((w18) new xi7((byte) 21)));
        e = y18Var;
        f = Arrays.asList(y18Var, new y18("italic", "PhotoEditorTypefaceItalic", new nw3((w18) new xi7((byte) 22))), new y18("serif", "PhotoEditorTypefaceSerif", new nw3((w18) new xi7((byte) 23))), new y18("condensed", "PhotoEditorTypefaceCondensed", new nw3((w18) new xi7((byte) 24))), new y18("mono", "PhotoEditorTypefaceMono", new nw3((w18) new xi7((byte) 25))), new y18("mw_bold", "PhotoEditorTypefaceMerriweather", new nw3((w18) new xi7((byte) 26))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public y18(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new nw3(new w18() { // from class: t18
            @Override // w18
            public final Typeface a() {
                Typeface createFromFile;
                createFromFile = Typeface.createFromFile(font.getFile());
                return createFromFile;
            }
        });
    }

    public static List a() {
        ArrayList arrayList = h;
        if (arrayList != null) {
            return arrayList;
        }
        if (arrayList == null && !i) {
            i = true;
            Utilities.i.b(new uj6((byte) 13));
        }
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
    
        if (r8 == null) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c() {
        v18 v18Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                v18 v18Var2 = null;
                v18Var2 = null;
                v18Var2 = null;
                v18Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font h2 = xi7.h(it.next());
                if (!h2.getFile().getName().contains("Noto")) {
                    File file = h2.getFile();
                    if (file != null) {
                        try {
                            randomAccessFile = new RandomAccessFile(file, "r");
                            try {
                                try {
                                    int readInt = randomAccessFile.readInt();
                                    if (readInt == 65536 || readInt == 1330926671) {
                                        int readUnsignedShort = randomAccessFile.readUnsignedShort();
                                        randomAccessFile.skipBytes(6);
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < readUnsignedShort) {
                                                int readInt2 = randomAccessFile.readInt();
                                                randomAccessFile.skipBytes(4);
                                                int readInt3 = randomAccessFile.readInt();
                                                randomAccessFile.readInt();
                                                if (readInt2 == 1851878757) {
                                                    randomAccessFile.seek(readInt3 + 2);
                                                    int readUnsignedShort2 = randomAccessFile.readUnsignedShort();
                                                    int readUnsignedShort3 = randomAccessFile.readUnsignedShort();
                                                    HashMap hashMap2 = new HashMap();
                                                    for (int i3 = 0; i3 < readUnsignedShort2; i3++) {
                                                        x18 x18Var = new x18(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(x18Var.b), x18Var);
                                                    }
                                                    v18 v18Var3 = new v18();
                                                    v18Var3.a = h2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    v18Var3.b = e(randomAccessFile, i4, (x18) hashMap2.get(1));
                                                    v18Var3.c = e(randomAccessFile, i4, (x18) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    v18Var2 = v18Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    qe4.g(e, true);
                                }
                            } catch (Throwable th) {
                                th = th;
                                randomAccessFile2 = randomAccessFile;
                                if (randomAccessFile2 != null) {
                                    try {
                                        randomAccessFile2.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            randomAccessFile = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            randomAccessFile.close();
                            break;
                        } catch (Exception unused3) {
                        }
                    }
                    if (v18Var2 != null) {
                        u18 u18Var = (u18) hashMap.get(v18Var2.b);
                        if (u18Var == null) {
                            u18Var = new u18();
                            u18Var.a = new ArrayList();
                            hashMap.put(v18Var2.b, u18Var);
                        }
                        u18Var.a.add(v18Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                u18 u18Var2 = (u18) hashMap.get((String) it2.next());
                if (u18Var2 != null) {
                    ArrayList arrayList2 = u18Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            v18Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((v18) arrayList2.get(i5)).c)) {
                                v18Var = (v18) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (v18Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                v18Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((v18) arrayList2.get(i6)).c)) {
                                    v18Var = (v18) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (v18Var == null && !arrayList2.isEmpty()) {
                            v18Var = (v18) arrayList2.get(0);
                        }
                    }
                    if (v18Var != null) {
                        arrayList.add(new y18(v18Var.a, ("Regular".equals(v18Var.c) || TextUtils.isEmpty(v18Var.c)) ? v18Var.b : v18Var.b + " " + v18Var.c));
                    }
                }
            }
        }
        pm.h3(new lg(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, x18 x18Var) {
        if (x18Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + x18Var.d);
        byte[] bArr = new byte[x18Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, x18Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        nw3 nw3Var = this.d;
        Typeface typeface = (Typeface) nw3Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((w18) nw3Var.b).a();
        nw3Var.c = a;
        return a;
    }

    public y18(String str, String str2, nw3 nw3Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = nw3Var;
    }
}
