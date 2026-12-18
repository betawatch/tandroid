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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class za8 {
    public static final za8 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final lu4 d;

    static {
        byte b = 17;
        za8 za8Var = new za8("roboto", "PhotoEditorTypefaceRoboto", new lu4(new tr7((byte) 22), b));
        e = za8Var;
        f = Arrays.asList(za8Var, new za8("italic", "PhotoEditorTypefaceItalic", new lu4(new tr7((byte) 23), b)), new za8("serif", "PhotoEditorTypefaceSerif", new lu4(new tr7((byte) 24), b)), new za8("condensed", "PhotoEditorTypefaceCondensed", new lu4(new tr7((byte) 25), b)), new za8("mono", "PhotoEditorTypefaceMono", new lu4(new tr7((byte) 26), b)), new za8("mw_bold", "PhotoEditorTypefaceMerriweather", new lu4(new tr7((byte) 27), b)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public za8(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new lu4((Object) new xa8() { // from class: ua8
            @Override // xa8
            public final Typeface a() {
                Typeface createFromFile;
                createFromFile = Typeface.createFromFile(font.getFile());
                return createFromFile;
            }
        }, (byte) 17);
    }

    public static List a() {
        ArrayList arrayList = h;
        if (arrayList != null) {
            return arrayList;
        }
        if (arrayList == null && !i) {
            i = true;
            Utilities.i.b(new us6((byte) 11));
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
        wa8 wa8Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                wa8 wa8Var2 = null;
                wa8Var2 = null;
                wa8Var2 = null;
                wa8Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font f2 = tr7.f(it.next());
                if (!f2.getFile().getName().contains("Noto")) {
                    File file = f2.getFile();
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
                                                        ya8 ya8Var = new ya8(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(ya8Var.b), ya8Var);
                                                    }
                                                    wa8 wa8Var3 = new wa8();
                                                    wa8Var3.a = f2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    wa8Var3.b = e(randomAccessFile, i4, (ya8) hashMap2.get(1));
                                                    wa8Var3.c = e(randomAccessFile, i4, (ya8) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    wa8Var2 = wa8Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    pj4.g(e, true);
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
                    if (wa8Var2 != null) {
                        va8 va8Var = (va8) hashMap.get(wa8Var2.b);
                        if (va8Var == null) {
                            va8Var = new va8();
                            va8Var.a = new ArrayList();
                            hashMap.put(wa8Var2.b, va8Var);
                        }
                        va8Var.a.add(wa8Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                va8 va8Var2 = (va8) hashMap.get((String) it2.next());
                if (va8Var2 != null) {
                    ArrayList arrayList2 = va8Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            wa8Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((wa8) arrayList2.get(i5)).c)) {
                                wa8Var = (wa8) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (wa8Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                wa8Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((wa8) arrayList2.get(i6)).c)) {
                                    wa8Var = (wa8) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (wa8Var == null && !arrayList2.isEmpty()) {
                            wa8Var = (wa8) arrayList2.get(0);
                        }
                    }
                    if (wa8Var != null) {
                        arrayList.add(new za8(wa8Var.a, ("Regular".equals(wa8Var.c) || TextUtils.isEmpty(wa8Var.c)) ? wa8Var.b : wa8Var.b + " " + wa8Var.c));
                    }
                }
            }
        }
        cm.f3(new of(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, ya8 ya8Var) {
        if (ya8Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + ya8Var.d);
        byte[] bArr = new byte[ya8Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, ya8Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        lu4 lu4Var = this.d;
        Typeface typeface = (Typeface) lu4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((xa8) lu4Var.b).a();
        lu4Var.c = a;
        return a;
    }

    public za8(String str, String str2, lu4 lu4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = lu4Var;
    }
}
