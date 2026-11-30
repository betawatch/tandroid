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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zy7 {
    public static final zy7 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final wn4 d;

    static {
        zy7 zy7Var = new zy7("roboto", "PhotoEditorTypefaceRoboto", new wn4((xy7) new xr7((byte) 12)));
        e = zy7Var;
        f = Arrays.asList(zy7Var, new zy7("italic", "PhotoEditorTypefaceItalic", new wn4((xy7) new xr7((byte) 13))), new zy7("serif", "PhotoEditorTypefaceSerif", new wn4((xy7) new xr7((byte) 14))), new zy7("condensed", "PhotoEditorTypefaceCondensed", new wn4((xy7) new xr7((byte) 15))), new zy7("mono", "PhotoEditorTypefaceMono", new wn4((xy7) new xr7((byte) 16))), new zy7("mw_bold", "PhotoEditorTypefaceMerriweather", new wn4((xy7) new xr7((byte) 17))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public zy7(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new wn4(new xy7() { // from class: uy7
            @Override // xy7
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
            Utilities.i.c(new zi6((byte) 11));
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
        wy7 wy7Var;
        RandomAccessFile randomAccessFile;
        ArrayList arrayList = new ArrayList(f);
        if (Build.VERSION.SDK_INT >= 29) {
            Iterator<Font> it = SystemFonts.getAvailableFonts().iterator();
            HashMap hashMap = new HashMap();
            while (true) {
                wy7 wy7Var2 = null;
                wy7Var2 = null;
                wy7Var2 = null;
                wy7Var2 = null;
                RandomAccessFile randomAccessFile2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Font g2 = xr7.g(it.next());
                if (!g2.getFile().getName().contains("Noto")) {
                    File file = g2.getFile();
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
                                                        yy7 yy7Var = new yy7(randomAccessFile);
                                                        hashMap2.put(Integer.valueOf(yy7Var.b), yy7Var);
                                                    }
                                                    wy7 wy7Var3 = new wy7();
                                                    wy7Var3.a = g2;
                                                    int i4 = readInt3 + readUnsignedShort3;
                                                    wy7Var3.b = e(randomAccessFile, i4, (yy7) hashMap2.get(1));
                                                    wy7Var3.c = e(randomAccessFile, i4, (yy7) hashMap2.get(2));
                                                    try {
                                                        randomAccessFile.close();
                                                    } catch (Exception unused) {
                                                    }
                                                    wy7Var2 = wy7Var3;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    ed4.g(e, true);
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
                    if (wy7Var2 != null) {
                        vy7 vy7Var = (vy7) hashMap.get(wy7Var2.b);
                        if (vy7Var == null) {
                            vy7Var = new vy7();
                            vy7Var.a = new ArrayList();
                            hashMap.put(wy7Var2.b, vy7Var);
                        }
                        vy7Var.a.add(wy7Var2);
                    }
                }
            }
            Iterator it2 = g.iterator();
            while (it2.hasNext()) {
                vy7 vy7Var2 = (vy7) hashMap.get((String) it2.next());
                if (vy7Var2 != null) {
                    ArrayList arrayList2 = vy7Var2.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            wy7Var = null;
                            break;
                        } else {
                            if ("Bold".equalsIgnoreCase(((wy7) arrayList2.get(i5)).c)) {
                                wy7Var = (wy7) arrayList2.get(i5);
                                break;
                            }
                            i5++;
                        }
                    }
                    if (wy7Var == null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                wy7Var = null;
                                break;
                            } else {
                                if ("Regular".equalsIgnoreCase(((wy7) arrayList2.get(i6)).c)) {
                                    wy7Var = (wy7) arrayList2.get(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (wy7Var == null && !arrayList2.isEmpty()) {
                            wy7Var = (wy7) arrayList2.get(0);
                        }
                    }
                    if (wy7Var != null) {
                        arrayList.add(new zy7(wy7Var.a, ("Regular".equals(wy7Var.c) || TextUtils.isEmpty(wy7Var.c)) ? wy7Var.b : wy7Var.b + " " + wy7Var.c));
                    }
                }
            }
        }
        hl.d3(new se(arrayList, (byte) 8));
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, yy7 yy7Var) {
        if (yy7Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + yy7Var.d);
        byte[] bArr = new byte[yy7Var.c];
        randomAccessFile.read(bArr);
        return new String(bArr, yy7Var.a == 1 ? StandardCharsets.UTF_16BE : StandardCharsets.UTF_8);
    }

    public final Typeface b() {
        wn4 wn4Var = this.d;
        Typeface typeface = (Typeface) wn4Var.c;
        if (typeface != null) {
            return typeface;
        }
        Typeface a = ((xy7) wn4Var.b).a();
        wn4Var.c = a;
        return a;
    }

    public zy7(String str, String str2, wn4 wn4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = wn4Var;
    }
}
