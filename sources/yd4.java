// default package

import java.io.File;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yd4 extends k06 implements ls4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yd4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // ls4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = zd4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    zd4.d.remove(file.getAbsolutePath());
                }
                return egf.a;
            case 1:
                ((cg5) this.c).dispose();
                return egf.a;
            case 2:
                File file2 = (File) ((gm8) this.c).invoke();
                String name = file2.getName();
                name.getClass();
                int lastIndexOf = name.lastIndexOf(46, name.length() - 1);
                if ((lastIndexOf != -1 ? name.substring(lastIndexOf + 1, name.length()) : "").equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    absoluteFile.getClass();
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            default:
                return iqg.c((rqf) this.c);
        }
    }
}
