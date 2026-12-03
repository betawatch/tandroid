// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class vk9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public vk9(int i, String str, String... strArr) {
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
            arrayList3.add(new vk9(R.drawable.iv_h1, qf6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new vk9(R.drawable.iv_h2, qf6.M0(2131754014, null), "##", "/h2"));
            d.add(new vk9(R.drawable.iv_h3, qf6.M0(2131754013, null), "###", "/h3"));
            d.add(new vk9(R.drawable.iv_h4, qf6.M0(2131754012, null), "####", "/h4"));
            d.add(new vk9(R.drawable.iv_h5, qf6.M0(2131754011, null), "#####", "/h5"));
            d.add(new vk9(R.drawable.iv_h6, qf6.M0(2131754010, null), "######", "/h6"));
            d.add(new vk9(R.drawable.iv_quote, qf6.M0(2131753981, null), "|", "/quote"));
            d.add(new vk9(R.drawable.iv_pullquote, qf6.M0(2131753982, null), "/pullquote"));
            d.add(new vk9(R.drawable.iv_code, qf6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new vk9(R.drawable.iv_footer, qf6.M0(2131754017, null), "/footer"));
            d.add(new vk9(R.drawable.iv_list, qf6.M0(2131754036, null), "-", "/list"));
            d.add(new vk9(R.drawable.iv_ordered_list, qf6.M0(2131754033, null), "1."));
            d.add(new vk9(R.drawable.iv_todo, qf6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new vk9(R.drawable.iv_details, qf6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new vk9(R.drawable.iv_button, qf6.M0(2131745723, null), "/button"));
            d.add(new vk9(R.drawable.iv_table, qf6.M0(2131754032, null), "/table"));
            d.add(new vk9(R.drawable.iv_math, qf6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new vk9(R.drawable.iv_divider, qf6.M0(2131754038, null), "---"));
            d.add(new vk9(R.drawable.iv_media, qf6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new vk9(R.drawable.iv_media, qf6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new vk9(R.drawable.iv_audio, qf6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new vk9(R.drawable.iv_location, qf6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            vk9 vk9Var = (vk9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = vk9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        Iterator it = vk9Var.c.iterator();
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
            arrayList.add(vk9Var);
        }
        return arrayList;
    }
}
