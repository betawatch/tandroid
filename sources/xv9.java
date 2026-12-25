// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class xv9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public xv9(int i, String str, String... strArr) {
        this.a = i;
        this.b = str;
        this.c = Arrays.asList(strArr);
    }

    public static ArrayList a(String str) {
        String trim = str == null ? "" : str.trim();
        if (trim.startsWith("/")) {
            trim = trim.substring(1);
        }
        String lowerCase = trim.toLowerCase();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = d;
        if (arrayList2 == null) {
            ArrayList arrayList3 = new ArrayList();
            d = arrayList3;
            arrayList3.add(new xv9(R.drawable.iv_h1, uo6.M0(2131753983, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new xv9(R.drawable.iv_h2, uo6.M0(2131753982, null), "##", "/h2"));
            d.add(new xv9(R.drawable.iv_h3, uo6.M0(2131753981, null), "###", "/h3"));
            d.add(new xv9(R.drawable.iv_h4, uo6.M0(2131753980, null), "####", "/h4"));
            d.add(new xv9(R.drawable.iv_h5, uo6.M0(2131753979, null), "#####", "/h5"));
            d.add(new xv9(R.drawable.iv_h6, uo6.M0(2131753978, null), "######", "/h6"));
            d.add(new xv9(R.drawable.iv_quote, uo6.M0(2131753949, null), "|", "/quote"));
            d.add(new xv9(R.drawable.iv_pullquote, uo6.M0(2131753950, null), "/pullquote"));
            d.add(new xv9(R.drawable.iv_code, uo6.M0(2131754008, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new xv9(R.drawable.iv_footer, uo6.M0(2131753985, null), "/footer"));
            d.add(new xv9(R.drawable.iv_list, uo6.M0(2131754004, null), "-", "/list"));
            d.add(new xv9(R.drawable.iv_ordered_list, uo6.M0(2131754001, null), "1."));
            d.add(new xv9(R.drawable.iv_todo, uo6.M0(2131753957, null), "[]", "/todo", "/checklist"));
            d.add(new xv9(R.drawable.iv_details, uo6.M0(2131753999, null), ">", "/toggle", "/details"));
            d.add(new xv9(R.drawable.iv_button, uo6.M0(2131745572, null), "/button"));
            d.add(new xv9(R.drawable.iv_table, uo6.M0(2131754000, null), "/table"));
            d.add(new xv9(R.drawable.iv_math, uo6.M0(2131754002, null), "/math", "/latex", "/expression"));
            d.add(new xv9(R.drawable.iv_divider, uo6.M0(2131754006, null), "---"));
            d.add(new xv9(R.drawable.iv_media, uo6.M0(2131754005, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new xv9(R.drawable.iv_media, uo6.M0(2131753998, null), "/video", "/vid", "/media"));
            d.add(new xv9(R.drawable.iv_audio, uo6.M0(2131754007, null), "/audio", "/music", "/media"));
            d.add(new xv9(R.drawable.iv_location, uo6.M0(2131754003, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            xv9 xv9Var = (xv9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = xv9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        Iterator it = xv9Var.c.iterator();
                        while (it.hasNext()) {
                            String lowerCase2 = ((String) it.next()).toLowerCase();
                            if (lowerCase2.startsWith("/")) {
                                lowerCase2 = lowerCase2.substring(1);
                            }
                            if (lowerCase2.startsWith(lowerCase)) {
                            }
                        }
                    } else {
                        if (split[i2].startsWith(lowerCase)) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            arrayList.add(xv9Var);
        }
        return arrayList;
    }
}
