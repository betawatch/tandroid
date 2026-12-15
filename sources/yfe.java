// default package

import java.io.PrintStream;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class yfe {
    public static final uhf a;

    static {
        uhf sfeVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            sfeVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new oge() : new sfe((byte) 0) : new sfe((byte) 1);
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = sfe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + sv7.Q1);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            sfeVar = new sfe((byte) 0);
        }
        a = sfeVar;
    }
}
